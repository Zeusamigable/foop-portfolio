import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // System.out.print("First Floor: ");
        int first_floor = sc.nextInt();
        // System.out.print("Last Floor: ");
        int last_floor = sc.nextInt();
        // System.out.print("Units per Floor: ");
        int num_units = sc.nextInt();
        
        int units = 1;
        int unitsper = 0;
        int totalunits = num_units * (last_floor - first_floor);
        if (first_floor == 13){
            totalunits = 0;
        } else if (first_floor == last_floor){
            totalunits = num_units;
        } else if (first_floor == 1){
            totalunits = num_units * ((last_floor - first_floor) + 1);
        }
        
        for (int i = first_floor; i <= last_floor; i++){
            if (first_floor != 13){
            System.out.printf("Floor %d: ", first_floor);
            for (int k = 0; k < num_units; k++){
                unitsper = first_floor * 100 + units;
                System.out.print(unitsper + "  ");
                units++;
                if (units > num_units){
                    units -= num_units;
                }
            }
            first_floor++;
            if (first_floor == 13){
                first_floor++;
                i++;
            }
            System.out.println(" ");
            }
        }
        System.out.printf("Total Units: %d%n", totalunits);

    }
}


// REAL ANSWER

// import java.util.Scanner;
// public class amigable{
//     public static void main(String[] args){
//         Scanner sc = new Scanner(System.in);
//         // System.out.print("First Floor: ");
//         int first_floor = sc.nextInt();
//         // System.out.print("Last Floor: ");
//         int last_floor = sc.nextInt();
//         // System.out.print("Units per Floor: ");
//         int num_units = sc.nextInt();
        
//         int totalunits = 0;
//         int units = 0;
//         for (int i = first_floor; i <= last_floor; i++){
//             if (i == 13){
//                 continue;
//             }
//             System.out.print("Floor " + i + ": ");
//                 for (int k = 1; k <= num_units; k++){
//                 units = i * 100 + k;
//                 System.out.print(units + " ");
//                 totalunits++;
//             }
//             first_floor++;
//             System.out.println(" ");

//         }
//         System.out.printf("Total Units: %d%n", totalunits);
        

//     }
// }


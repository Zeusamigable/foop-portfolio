import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // System.out.print("Exercise: ");
        String name = sc.nextLine();
        // System.out.print("Sets: ");
        int sets = sc.nextInt();
        // System.out.print("Reps: ");
        int reps = sc.nextInt();
        
        int totalreps = 0;
        int rep = 1;
        
        System.out.printf("Exercise: %s%n", name);
        for (int i = 1; i <= sets; i++){
            System.out.print("Set " + i+ ": ");
            for (int k = 1; k <= reps; k++){
                System.out.print(rep + " ");
                if (k == reps){
                    rep -= reps;
                }
                rep++;
                totalreps++;
            }
            System.out.println(" ");
        }
        
        System.out.printf("Total Reps: %d%n", totalreps);
    }
}
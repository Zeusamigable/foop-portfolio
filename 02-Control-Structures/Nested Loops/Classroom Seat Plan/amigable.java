import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Number of seats in rows: ");
        int seatsper = sc.nextInt();
        
        int seats = 1;
        int totalseats = rows * seatsper;
        
        for (int i = 1; i <= rows; i++){
            System.out.print("Row " + i + ':');
            System.out.print("     ");
            for (int k = 1; k <= seatsper; k++){
                System.out.print(seats);
                seats++;
                System.out.print("     ");
            }    
            System.out.println("     ");
        }    
        System.out.printf("Total Seats: %d%n", totalseats);
    }
}
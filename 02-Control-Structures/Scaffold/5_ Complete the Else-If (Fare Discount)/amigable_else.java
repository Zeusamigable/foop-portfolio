import java.util.Scanner;
public class amigable_else{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Passenger Type: ");
        char type = sc.next().charAt(0);
        
        //Calculation
        final double FARE = 13.00;
        final double DISCOUNT = .80;
        double fare_discount = FARE * DISCOUNT;
        
        if (type == 'S' || type == 's') {
            System.out.println("Passenger: Student");
            System.out.printf("Fare: P%.2f%n", fare_discount);
        } else if (type == 'C' || type == 'c') {
            System.out.println("Passenger: Senior Citizen");
            System.out.printf("Fare: P%.2f%n", fare_discount);
        } else if (type == 'P' || type == 'p') {
            System.out.println("Passenger: PWD");
            System.out.printf("Fare: P%.2f%n", fare_discount);
        } else if (type == 'R' || type == 'r') {
            System.out.println("Passenger: Regular");
            System.out.printf("Fare: P%.2f%n", FARE);
        }
        sc.close();
    }
}
import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // System.out.print("Name: ");
        String name = sc.nextLine();
        // System.out.print("Letter: ");
        char type = sc.next().charAt(0);
        // System.out.print("Days: ");
        int days = sc.nextInt();
        
        System.out.printf("Borrower: %s%n", name);
        double ratePerDay;
        if (type == 'r' || type == 'R'){
            ratePerDay = 20.00;
        } else if (type == 'F' || type == 'f'){
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        
        double fine = ratePerDay * days;
        System.out.printf("Days Overdue: %d%n", days);
        System.out.printf("Fine: P%.2f%n", fine);
        
        if (fine >= 100.00){
        System.out.printf("Borrowing: Suspended");
        } else {
            System.out.printf("Borrowing: Allowed");
        }
    }
}
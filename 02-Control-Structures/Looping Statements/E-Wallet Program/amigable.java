// REPEAT IF MAY TIME - Zeus
import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // System.out.print("Balance: ");
        double balance = sc.nextDouble();
        // System.out.print("Menu Choice: ");
        int choice = sc.nextInt();
        
        switch (choice) {
            case 1:
                // System.out.print("Add to Balance: ");
                double add_balance = sc.nextDouble();
                balance = balance + add_balance;
                System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", add_balance, balance);
                break;
                
            case 2:
                // System.out.print("Subract to Balance: ");
                double sub_balance = sc.nextDouble();
                if (balance >= sub_balance){
                    balance -= sub_balance;
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n", sub_balance, balance);
                } else if (balance < sub_balance){
                    System.out.println("Payment declined. Not Enough balance");
                }
                break;
            
            case 3:
                System.out.printf("Balance: P%.2f%n", balance);
                break;
            
            case 4:
                System.out.print("Thank you!");
                break;
                
            default:
            System.out.println("Invalid choice.");
        }
        
        //  Ugly Code- Gi copy n paste lng
        while (choice != 4){
            // System.out.print("Menu Choice: ");
            int new_choice = sc.nextInt();
            choice = new_choice;
        
        
        switch (choice) {
            case 1:
                // System.out.print("Add to Balance: ");
                double add_balance = sc.nextDouble();
                balance = balance + add_balance;
                System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", add_balance, balance);
                break;
                
            case 2:
                // System.out.print("Subract to Balance: ");
                double sub_balance = sc.nextDouble();
                if (balance >= sub_balance){
                    balance -= sub_balance;
                    System.out.printf("Payment: P%.2f | Balance: P%.2f%n", sub_balance, balance);
                } else if (balance < sub_balance){
                    System.out.println("Payment declined. Not Enough balance");
                }
                break;
            
            case 3:
                System.out.printf("Balance: P%.2f%n", balance);
                break;
            
            case 4:
                System.out.println("Thank you!");
                break;
                
            default:
            System.out.println("Invalid choice.");
        }
        }
        
        
        if (choice == 4){
            System.out.printf("Final Balance: P%.2f%n", balance);
        }
    }
}
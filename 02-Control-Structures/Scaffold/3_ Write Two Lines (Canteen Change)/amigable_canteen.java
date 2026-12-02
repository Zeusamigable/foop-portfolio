import java.util.Scanner;
public class amigable_canteen{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Price of the meal: ");
        double price = sc.nextDouble();
        System.out.print("Quantity");
        int quantity = sc.nextInt();
        System.out.print("Cash Given: ");
        double cashGiven = sc.nextDouble();
        
        //Calculation
        double total = price * quantity;
        double change = cashGiven - total;
        
        //Print
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cashGiven);
        System.out.printf("Change: P%.2f%n", change);
    }
}
import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // System.out.print("Item: ");
        String item = sc.nextLine();
        // System.out.print("Price: ");
        double price = sc.nextDouble();
        // System.out.print("Amount Saved Each Week: ");
        double saved = sc.nextDouble();
        
        double money = 0;
        double extra = 0;
        int week = 0;
        
        while (money < price){
            week++;
            money += saved;
            System.out.printf("Week %d: P%.2f%n", week, money);
            
        }
        extra = money - price;
        
        System.out.printf("Item: %s%n", item);
        System.out.printf("Weeks Needed: %d%n", week);
        System.out.printf("Extra Money: P%.2f%n", extra);
        
    }
}
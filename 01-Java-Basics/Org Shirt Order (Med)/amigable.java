import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Number of shirts: ");
        int how_many_shirts = input.nextInt();
        input.nextLine(); //BUFFER LINE12
        System.out.print("Buyer: ");
        String name = input.nextLine();
        System.out.print("Size of shirt: ");
        String size_full = input.nextLine();
        System.out.print("How much will you be paying: ");
        double paying = input.nextDouble();
        
        // Price
        double price_shirt = 285.00;
        char size_small = size_full.charAt(0); //        char size_small = (char)(size_full[0]);
        int shirt_pack = 5;
        double total_cost = price_shirt * (double)how_many_shirts;
        int packs = how_many_shirts / shirt_pack;
        int loose_shirt = how_many_shirts % shirt_pack;
        int percent_paid = (int)((paying / total_cost) * 100);
        double balance = total_cost - paying;
        boolean fullypaid = paying >= total_cost;
        
        //
        
        //OUTPUT
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n",size_small);
        System.out.printf("Shirts: %d%n", how_many_shirts);
        System.out.printf("Packs of 5: %d%n", packs);
        System.out.printf("Loose Shirts: %d%n",loose_shirt);
        System.out.printf("Total Cost: P%.2f%n", total_cost);
        System.out.printf("Amount Paid: P%.2f%n", paying);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.println("Percent Paid: " + percent_paid + "%");
        // System.out.printf("Percent Paid: %d%%%n", percent_paid);
        System.out.printf("Fully Paid: %b%n", fullypaid);
    }
}
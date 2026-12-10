import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numOfStu = sc.nextInt();
        
        final double TRUEPRICE = 350.00;
        double amount_paid = 0;
        double total_collected = 0;
        double total_need = TRUEPRICE * numOfStu;
        int fully_paid = 0;
        int partial = 0;
        int unpaid = 0;
        
        
        for (int i = 1; i <= numOfStu; i++){
            amount_paid = sc.nextDouble();
            System.out.printf ("Student %d: ", i);
            if (amount_paid < 0){
                System.out.println("Invalid amount");
                continue;
            }
            total_collected += amount_paid;
            System.out.printf("P%.2f",amount_paid);
            if (amount_paid >= TRUEPRICE){
                System.out.print(" Fully Paid\n");
                fully_paid++;
            } else if (amount_paid < TRUEPRICE && amount_paid > 0){
                System.out.print(" Partial\n");
                partial++;
            } else if (amount_paid == 0) {
                System.out.print(" Unpaid\n");
                unpaid++;
            }
        }
        double remaining_balance = total_need - total_collected;
        
        System.out.printf("Fully Paid: %d%n", fully_paid);
        System.out.printf("Partial: %d%n", partial);
        System.out.printf("Unpaid: %d%n", unpaid);
        System.out.printf("Total Collected: P%.2f%n", total_collected);
        System.out.printf("Remaining Balance: P%.2f%n", remaining_balance);
    }
}
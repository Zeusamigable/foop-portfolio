import java.util.Scanner;
public class amigable_allowance{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Weekly Allowance: ");
        double allowance = sc.nextDouble();
        
        //Calculation
        double daily = allowance / 5.0;
        //Print
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", allowance);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
    }
}
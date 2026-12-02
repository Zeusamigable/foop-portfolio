import java.util.Scanner;
public class amigable {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("How many days: ");
        int days = sc.nextInt();
        
        int total = 0;
        int steps = 0;
        int goalDays = 0;
        final int GOAL = 10000;
        
        for (int i = 1; i <= days; i++){
                steps = sc.nextInt();
                total += steps;
                if (steps >= GOAL){
                    goalDays++;
                }
                System.out.println("Day " + i + ": " + steps + " steps");
        }
        double averageSteps = total / (double) days;
        System.out.printf("Total Steps: %d%n", total);
        System.out.printf("Average Steps: %.2f%n", averageSteps);
        System.out.printf("Days Goal Reached: %d%n", goalDays);
        
    }
}

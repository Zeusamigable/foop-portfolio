import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int days = sc.nextInt();
        
        final double price = 15.00;
        final int maxPieces = 120;
        int piece = 0;
        int totalDay = 0;
        int soldOut = 0;

        for (int i = 1; i <= days; i++){
            piece = sc.nextInt();
            totalDay += piece;
            if (piece >= maxPieces){
                soldOut++;
            }
            System.out.println("Day " + i + ": " + piece + " pieces");
        }
        double totalSales = totalDay * price;
        double average = totalDay / (double) days;
        
        
        System.out.printf("Total Pieces: %d%n", totalDay);
        System.out.printf("Total Sales: P%.2f%n", totalSales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.printf("Sold-Out Days: %d%n", soldOut);
    }
}
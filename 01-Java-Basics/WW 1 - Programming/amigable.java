import java.util.Scanner;
public class amigable{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        // System.out.print("Number of Containers: ");
        int numContainers = input.nextInt();
        input.nextLine();
        // System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("How much will you be paying: ");
        double paying = input.nextDouble();
        
        //Consts
        final int containerWeight = 5;
        final double REFILL = 25.00;
        final double LITERS_PER_CONTAINER = 18.9;
        final int CONTAINERS_PER_TRIP = 6;
        
        //Calculations
        int waterDeliverLiters = (int) (LITERS_PER_CONTAINER * numContainers);
        int tricycleTrips = numContainers / CONTAINERS_PER_TRIP;
        int extraContainer = numContainers % CONTAINERS_PER_TRIP;
        double totalCost = (double) numContainers * REFILL;
        double change = paying - totalCost;
        boolean exactPayment = paying == totalCost;
        
        //Print
        System.out.printf("Customer: %s%n", name);
        System.out.printf("Containers: %d%n", numContainers);
        System.out.printf("Water Delivered: %d liters%n", waterDeliverLiters);
        System.out.printf("Full Trips: %d%n", tricycleTrips);
        System.out.printf("Extra Containers: %d%n", extraContainer);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Cash: P%.2f%n", paying);
        System.out.printf("Change: P%.2f%n", change);
        System.out.printf("Exact Payment: %b%n", exactPayment);
    }
}
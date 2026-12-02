import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Buyer: ");
        String buyer = input.nextLine();
        System.out.print("Number of people: ");
        int num_people = input.nextInt();
        System.out.print("Total travel time: ");
        int travel_time = input.nextInt();
        System.out.print("Budget per person: ");
        double budget_per = input.nextDouble();
        
        //Consts
        double boat_fare_per = 30.00 * 2;
        double entrance_fee_per = 150.00;
        double cottage = 1500.00;
        
        //Calculations
        double total_boat = boat_fare_per * num_people;
        double total_entrance = entrance_fee_per * num_people;
        double total_trip = total_boat + total_entrance + cottage;
        double total_budget_per = total_trip / num_people;
        int total_hrs = travel_time / 60;
        int total_minutes = travel_time % 60;
        boolean within_budget = budget_per >= total_budget_per;
        
        //Output
        System.out.println("Day Trip to: \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", buyer);
        System.out.printf("Group Size: %d%n", num_people);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", total_boat);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", total_entrance);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", total_trip);
        System.out.printf("%-14s%12.2f%n", "Per Person", total_budget_per);
        System.out.printf("Travel Time %d hr %d min %n", total_hrs, total_minutes);
        System.out.printf("%-14s%b%n", "Within Budget: ", within_budget);
        
    }
}
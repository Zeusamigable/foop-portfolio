import java.util.Scanner;
public class amigable{
    public static double getBaseFare(double km){
        double baseFare = 13.00;
        if (km > 4){
            km -= 4;
            baseFare += km * 1.80;
        }
        return baseFare;
    }
    
    public static double getDiscountedFare(double baseFare, char type){
        double discountedFare = 0;
        if (type == 'S' || type == 'C' || type == 'P'){
            double beforediscountapplied = baseFare * .20;
            // discount applied
            discountedFare = baseFare - beforediscountapplied;
        } else {
            discountedFare = baseFare;
        }
        return discountedFare;
    }
    
    public static String getTypeName(char type){
        String typeName = "";
        if (type == 'S'){
            typeName = "Student";
        } else if (type == 'C'){
            typeName = "Senior Citizen";
        } else if (type == 'P'){
            typeName = "PWD";
        } else {
            typeName = "Regular";
        }
        return typeName;
    }
    
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int passengers = sc.nextInt();
        double totalFare = 0;
        
        for (int i = 1; i <= passengers; i++){
            char type = sc.next().charAt(0);
            double km = sc.nextDouble();            
            double baseFare = getBaseFare(km);
            double discountedFare = getDiscountedFare(baseFare, type);
            String typeName = getTypeName(type);
            getBaseFare(km);
            getDiscountedFare(baseFare, type);
            getTypeName(type);
            
            totalFare += discountedFare;
            
            System.out.printf("Passenger %d: %s, %.1f km, P%.2f%n", i, typeName, km, discountedFare);
        }
        System.out.printf("Total Fare: P%.2f%n", totalFare);
    }
}


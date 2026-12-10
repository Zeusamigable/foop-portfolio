import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String plate = sc.nextLine();
        char carType = sc.next().charAt(0);
        
        String vehicle = "";
        int hrsPark = 1;
        int totalHrsPark = 0;
        double parkingFee = 0;
        double carPrice = 50.00;
        double motorPrice = 30.00;
        double nightFee = 0;
        double totalprice = 0;
        
        switch (carType){
            case 'C':
                hrsPark = sc.nextInt();
                totalHrsPark += hrsPark;
                if (hrsPark > 12){
                    nightFee += 150.00;
                }
                parkingFee += carPrice;
                if (hrsPark > 3){
                    hrsPark -= 3;
                    parkingFee += (hrsPark * 20.00);
                }
                vehicle = "Car";
                totalprice = parkingFee + nightFee;
                break;
            
            case 'M':
                hrsPark = sc.nextInt();
                totalHrsPark += hrsPark;
                if (hrsPark > 12){
                    nightFee += 150.00;
                }
                parkingFee += motorPrice;
                if (hrsPark > 3){
                    hrsPark -= 3;
                    parkingFee += (hrsPark * 10.00);
                }
                vehicle = "Motorcycle";
                totalprice = parkingFee + nightFee;
                break;
        }
        if (carType != 'C' && carType != 'M'){
            System.out.println("Invalid vehicle type");
        } else {
            System.out.printf("Plate Number: %s%n", plate);
            System.out.printf("Vehicle: %s%n", vehicle);
            System.out.printf("Hours Parked: %d%n", totalHrsPark);
            System.out.printf("Parking Fee: P%.2f%n", parkingFee);
            System.out.printf("Overnight Fee: P%.2f%n", nightFee);
            System.out.printf("Total: P%.2f%n", totalprice);
        }
    }
}
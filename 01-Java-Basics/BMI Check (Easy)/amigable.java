import java.util.Scanner;
public class amigable {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("Weight: ");
        double weight = input.nextDouble();
        // System.out.print("Height: ");
        double height_centimeters = input.nextDouble();
        // Math
        double height_meters = height_centimeters / 100;
        double bmi = weight / (height_meters * height_meters);
        double lowest_normal = 18.5;
        double overweight = 25.0;
        boolean normal = bmi >= lowest_normal && bmi < overweight;
        
        //Output
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", height_meters);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b%n", normal);
        
    }
}
import java.util.Scanner;
public class amigable{
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // System.out.print("Name: ");
        String name = sc.nextLine();
        // System.out.print("1st Grade: ");
        int grade1 = sc.nextInt();
        // System.out.print("2nd Grade: ");
        int grade2 = sc.nextInt();
        // System.out.print("3rd Grade: ");
        int grade3 = sc.nextInt();
        // System.out.print("4th Grade: ");
        int grade4 = sc.nextInt();
        
        
        //Calculation
        double average = (grade1 + grade2 + grade3 + grade4) / 4.0;
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", average);
        if (average >= 90){
            System.out.println("Descriptor: Outstanding");
        } else if (average >= 85){
            System.out.println("Descriptor: Very Satisfactory");
        } else if (average >= 80){
            System.out.println("Descriptor: Satisfactory");
        } else if (average >= 75){
            System.out.println("Descriptor: Fairly Satisfactory");
        } else
            System.out.println("Descriptor: Did Not Meet Expectations");
            
        if (average >= 75){
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
        
        if (average >= 98){
            System.out.println("Honor: With Highest Honors");
        } else if (average >= 95) {
            System.out.println("Honor: With High Honors");
        } else if (average >= 90) {
            System.out.println("Honor: With Honors");
        } else {
            System.out.println("Honor: None");
        }
    }
}

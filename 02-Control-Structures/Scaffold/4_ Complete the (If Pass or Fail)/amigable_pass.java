import java.util.Scanner;
public class amigable_pass{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Grade: ");
        int grade = sc.nextInt();
        
        //Calculation
        //Print
        System.out.printf("Name: %s%n",name);
        System.out.printf("Grade: %d%n", grade);
        if (grade >= 75)
        System.out.println("Remarks: Passed");
        else
        System.out.println("Remarks: Failed");
    }
}
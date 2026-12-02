import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Written Work Grade: ");        
        double ww = input.nextDouble();
        System.out.print("Performance Task Grade: ");
        double pt = input.nextDouble();
        // Calculate Scores: Grade before exam
        double before_exam_ww = (ww * 0.20);
        double before_exam_pt = (pt * .50);
        double total_before_exam = before_exam_ww + before_exam_pt;
        // Exam Score Needed
        double minus_exam = 75 - total_before_exam;
        double exam_needed = minus_exam / .30;
        // Highest Possible Grade
        double highest_exam = total_before_exam + (100 * .30);
        
        System.out.printf("Name: %s\n", name);
        System.out.printf("Written Work: %.2f%n", ww);
        System.out.printf("Performance Task: %.2f%n", pt);
        System.out.printf("Grade Before Exam: %.2f%n", total_before_exam);
        System.out.printf("Exam Score Needed: %.2f%n", exam_needed);
        System.out.printf("Highest Possible Grade: %.2f%n", highest_exam);
    }
}
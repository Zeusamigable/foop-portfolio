import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("How many grades will you input? ");
        int gradesInput = sc.nextInt();
        
        int[] grades = new int[gradesInput];
        int pass = 0;
        int fail = 0;
        
        for (int i = 0; i < gradesInput; i++){
            System.out.printf("Enter grade %d: ", (i + 1));
            grades[i] = sc.nextInt();
            if (grades[i] >= 75){
                pass++;
            } else{
                fail++;
            }
            
        }
        sc.nextLine();
        System.out.println("Results: ");
        System.out.printf("Pass: %d%n", pass);
        System.out.printf("Fail: %d%n", fail);
    }   
}
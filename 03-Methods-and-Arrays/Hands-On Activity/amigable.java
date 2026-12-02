import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Your favorite numbers are:");
        int[] favNumArray = new int[5];
        for(int i = 0; i < 5; i++){
            int favNum = sc.nextInt();
            favNumArray[i] = favNum;
            System.out.println("Number " + (i + 1) + ": " + favNumArray[i]);
        }
        
    }
}
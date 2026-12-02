public class Amigable {
    public static void main(String[] args) {
        int totalseconds = 4000;
        int hrs = totalseconds / 3600;
        int mins = (totalseconds % 3600) / 60; // int mins, it gets the leftovers of totalsecs/3600 for it to be divided by 60
        int sec = totalseconds % 60;
        System.out.println(totalseconds +" seconds = " + hrs + " hr " + mins + " min " + sec + " sec");
        
        double avg = (double) (85 + 90 + 78) / 3; // double avg represents the datatype, whule (double) represents the typecast 
        System.out.println("Average of 85, 90, 78 = " + avg);
        
        boolean even = 4000 % 2 == 0; // Use % or Module to get the remainder 
        System.out.println("Is 4000 even? " + even);
    }
}
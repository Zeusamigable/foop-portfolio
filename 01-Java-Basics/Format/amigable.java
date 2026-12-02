public class amigable {
    public static void main(String[] args){
        String name = "Mount Apo";
        int height_meter = 2954;
        double feet = 3.28084;
        double height_feet = height_meter * feet;
        
        System.out.printf("Mountain: %s%nHeight: %d meters%nHeight in feet: %.2f%n", name, height_meter, height_feet);
        
    }
}
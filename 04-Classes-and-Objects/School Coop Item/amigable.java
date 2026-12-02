import java.util.Scanner;
public class amigable{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        String name = sc.nextLine();
        double price = sc.nextDouble();
        int stock = sc.nextInt();
        
        CoopItem item = new CoopItem();
        item.setName(name);
        item.setPrice(price);
        item.setStock(stock);
        item.showItem();
        

        Double newPrice = sc.nextDouble();
        if (newPrice > 0){
            item.setPrice(newPrice);
        }
        System.out.println("After price update:");
        item.showItem();
    }
}
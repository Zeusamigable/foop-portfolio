public class CoopItem{
    private String name;
    private double price;
    
    
    public CoopItem(){}
    public CoopItem(String name, double price){
        this.name = name;
        setPrice(price);
    }
    
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return price;
    }
        
    public void setName(String name){
        this.name = name;
    }
    
    
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        }
    }


    public void showInfo(){
        System.out.printf("Item: %s%n", name);
        System.out.printf("Price: P%.2f%n", price);
    }
    
}
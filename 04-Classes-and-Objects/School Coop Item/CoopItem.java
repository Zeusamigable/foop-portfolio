public class CoopItem{
    private String name;
    private double price;
    private int stock;
    
    
    public void setName(String name){
        this.name = name;
    }
    
    public void setPrice(double price){
        this.price = price;
    }
    public void setStock(int stock){
        this.stock = stock;
    }
    
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return price;
    }
    
    public int getStock(){
        return stock;
    }

    
    public void showItem(){
        System.out.printf("Item: %s%n", name);
        System.out.printf("Price: P%.2f%n", price);
        if (price <= 0){
            
        }
        System.out.printf("Stock: %d%n", stock);
    }
    
    
}
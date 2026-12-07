public class Book extends CoopItem{
    private String author;
    
    public Book(String name, double price, String author){
        super(name, price);
        this.author = author;
    }

    public String getAuthor(){
        return author;
    }
        
    public void setAuthor(String author){
        this.author = author;
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.printf("Author: %s", author);
        System.out.println("");
    }
}
import java.util.Scanner;

public class SchoolCoop{
    private double price;
    private String itemName;
    private int stock;
    private double newPrice;
    Scanner input = new Scanner(System.in);
    public SchoolCoop(double price, String itemName, int stock, double newPrice){
        this.price = price;
        this.itemName = itemName;
        this.stock = stock;
        this.newPrice = newPrice;
    }
   
    public String getItemName(){
        return itemName;
    }
    public double getPrice(){
        return price;
    }
    public int getStock(){
        return stock;
    }
    public void setPrice(double price){
        if (price > 0){
            this.price = price;
        }
    }
    public void showDescription(){
        System.out.printf("Item: %s%nPrice: P%.2f%nStock: %d%n", itemName, price, stock);
    }
}
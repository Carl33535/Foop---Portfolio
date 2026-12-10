import java.util.Scanner;

public class Main{
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        String itemName = input.nextLine();
        double price = input.nextDouble();
        int stock = input.nextInt();
        double newPrice = input.nextDouble();
        SchoolCoop coop = new SchoolCoop(price, itemName, stock, newPrice);
        coop.getItemName();
        coop.getStock();
        coop.showDescription();
        System.out.printf("After price update:%n");
        coop.setPrice(newPrice);
        coop.showDescription();
    }
}
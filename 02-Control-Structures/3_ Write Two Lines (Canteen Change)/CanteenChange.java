import java.util.Scanner;

public class CanteenChange{
    public static void main(String[] args){
        Scanner mainInput = new Scanner(System.in);
        double price =  mainInput.nextDouble();
        mainInput.nextLine();
        double quantity = mainInput.nextDouble();
        double budget = mainInput.nextDouble();
        double total = price * quantity;
        double change = budget - total;
        System.out.printf("Total: P%.2f%nCash: P%.2f%nChange: P%.2f%n", total, budget, change);
    }
}
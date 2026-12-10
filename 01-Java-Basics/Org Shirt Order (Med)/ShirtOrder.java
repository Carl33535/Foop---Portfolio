import java.util.Scanner;

public class ShirtOrder{
    public static void main(String[] args){
        Scanner mainInput = new Scanner(System.in);
        int quantity = mainInput.nextInt();
        mainInput.nextLine();
        String userName = mainInput.nextLine();
        char size = mainInput.next().charAt(0);
        double payment = mainInput.nextDouble();
        int packsFive = quantity / 5;
        int looseShirts = quantity - (packsFive * 5);
        double price = 285.00;
        double totalCost = quantity * price;
        double amountLeft = totalCost - payment;
        int percent = (int) ((payment / totalCost) * 100);
        boolean fullyPaid = payment >= totalCost;
        System.out.printf("Buyer: %s%nSize: %c%nShirts: %d%nPacks of 5: %d%nLoose Shirts: %d%nTotal Cost: P%.2f%nAmount Paid: P%.2f%nBalance: P%.2f%nPercent Paid: %d%% %nFully Paid: %b%n ", userName, size, quantity, packsFive, looseShirts, totalCost, payment, amountLeft, percent, fullyPaid);
    }
}
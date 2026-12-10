import java.util.Scanner;

public class Wallet{
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = input.nextDouble();
        boolean answer = true;
        while(answer){
            int choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1: 
                    double add = input.nextDouble();
                    balance += add ;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", add, balance);
                    break;
                case 2: 
                    double price = input.nextDouble();
                    if (balance >= price) {
                        balance = balance - price;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", price, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4: 
                    System.out.println("Thank you!");
                    System.out.printf("Final Balance: P%.2f%n", balance);
                    answer = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
           
            
        }
    }
}
import java.util.Scanner;

public class Savings{
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double price = input.nextDouble();
        double payment = input.nextDouble();
        int weeks = (int) Math.ceil(price / payment);
        int week = 1;
        
        double weeklyPay = payment;
        while (week <= weeks) {
            System.out.printf("Week %d: P%.2f%n", week, weeklyPay);
            if (weeklyPay < price){
            weeklyPay += payment;
            }
            week++;
            
        }
        double extraMoney = weeklyPay - price;
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money: P%.2f%n", name, weeks, extraMoney);
    }
}
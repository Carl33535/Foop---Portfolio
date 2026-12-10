import java.util.Scanner;
public class Allowance{
    public static void main(String[] args){
        Scanner janzen = new Scanner(System.in);
        String name = janzen.nextLine();
        double money = janzen.nextDouble();
        double daily = money / 5;
        System.out.printf("Name: %s%nWeekly Allowance: P%.2f%nDaily Allowance: P%.2f", name, money, daily);
    }
}
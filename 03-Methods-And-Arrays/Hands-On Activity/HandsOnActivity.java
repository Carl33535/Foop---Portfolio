import java.util.Scanner;

public class HandsOnActivity{
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        int count = 1;
        int[] number = new int[5];
        for (int num = 0; num < 5; num++){
            number[num] = input.nextInt();
        }
        System.out.println("Your favorite numbers are:");
         for (int num = 0; num < 5; num++){
           System.out.printf("Number %d: %d%n", count, number[num]);
           count++;
        }
    }
}
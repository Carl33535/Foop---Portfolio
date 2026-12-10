import java.util.Scanner;

public class Tracker{
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        final int goals = 10000;
        int days = input.nextInt();
        
        int total = 0;
        int goalDays = 0;
        for (int day = 1; day <= days; day++){
            int step = input.nextInt();
            System.out.printf("Day %d: %d steps%n", day, step);
            total += step;
            if (step >= goals) {
                goalDays++;
            }
        }
        double average = (double) total / days;
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.println("Days Goal Reached: " + goalDays);
        input.close();
    }
}
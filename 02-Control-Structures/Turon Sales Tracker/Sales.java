import java.util.Scanner;

public class Sales{
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        final double price = 15.00;
        int totalpiece = 0;
        int soldOut = 0;
        int days = input.nextInt();
        for (int day = 1; day <= days; day++){
            int pieces = input.nextInt();
            System.out.printf("Day %d: %d pieces%n", day, pieces);
            totalpiece += pieces;
            if (pieces >= 120){
                soldOut++;
            }
        }
        double totalsales = (double) totalpiece * price;
        double average = (double) totalpiece / days;
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%nSold-Out Days: %d%n", totalpiece, totalsales, average, soldOut);
    }
}
import java.util.Scanner;

public class Library{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        char letter = input.next().charAt(0);
        int days = input.nextInt();
        double dayRate;
        if (letter == 'R') {
        dayRate = 20.00;
        } else if (letter == 'F') {
        dayRate = 10.00;
        } else {
        dayRate = 5.00;
        } double fine = (double) (days * dayRate);
        System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%n", name, days, fine);
        if (fine >= 100) {
            System.out.println("Borrowing: Suspended");
        } else {
            System.out.println("Borrowing: Allowed");
        }
    }
}
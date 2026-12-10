import java.util.Scanner;

public class Seat{
    public static void main (String[] args) {
    Scanner input = new Scanner(System.in);
    int rows =  input.nextInt();
    input.nextLine();
    int columns = input.nextInt();
    int seat = 1;
    for (int row = 1; row <= rows; row++){
        System.out.printf("Row %d:", row);
        for (int column = 1; column <= columns; column++) {
            System.out.printf("%4d%n", seat);
            seat++;
        }
    }
    System.out.println("Total Seats: " + (seat - 1));
    }
}
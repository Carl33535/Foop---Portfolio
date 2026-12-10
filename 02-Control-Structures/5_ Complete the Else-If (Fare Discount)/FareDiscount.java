import java.util.Scanner;

public class FareDiscount{
    public static void main(String[] args){
        Scanner mainInput = new Scanner(System.in);
        final double minimum = 13;
        final double discount = 0.20;
        char letter = mainInput.next().charAt(0);
        double fare;
        if (letter == 'S') {
            System.out.println("Passenger: Student");
            fare = minimum - minimum * discount;
        } else if (letter == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = minimum - minimum * discount;
        } else if (letter == 'P'){
             System.out.println("Passenger: PWD");
            fare = minimum - minimum * discount;
        } else {
             System.out.println("Passenger: Regular");
            fare = minimum;
        } 
        System.out.printf("Fare: P%.2f%n", fare);
    }
}
import java.util.Scanner;

public class TripBudget{
    public static void main(String[] args){
        Scanner mainInput = new Scanner(System.in);
        String userName = mainInput.nextLine();
        int groupSize =  mainInput.nextInt();
        mainInput.nextLine();
        int time = mainInput.nextInt();
        int personBudget =  mainInput.nextInt();
        double boatPrice = ((30 * 2) * groupSize);
        double feeEntrance = 150 * groupSize;
        double cottage = 1500.00;
        double totalPrice = boatPrice + feeEntrance + cottage;
        double perPerson = ((cottage / groupSize) + 30 * 2 + 150);
        int travelTime = time / 60;
        int minutes = time % 60;
        boolean fitsBudget =  personBudget >= perPerson;
        System.out.printf("Day trip to \"Island Garden City of Samal\" %nLeader: %s%nGroup Size: %d%n%-14s%12s%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%n%-14s%12.2f%nTravel Time: %d hr %d min%nWithin Budget: %b%n", userName, groupSize, "Item", "Amount (P)", "Boat Fare", boatPrice, "Entrance Fee", feeEntrance, "Cottage", cottage, "Total", totalPrice, "Per Person", perPerson, travelTime, minutes, fitsBudget);
    }
}
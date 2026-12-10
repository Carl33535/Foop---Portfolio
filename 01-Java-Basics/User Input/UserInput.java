import java.util.Scanner;

public class UserInput{
    public static void main(String[] args){
        Scanner mainInput = new Scanner(System.in);
        System.out.print("User: ");
        String user = mainInput.nextLine();
        System.out.print("Written Work: ");
        double writtenWork =  mainInput.nextDouble();
        mainInput.nextLine();
        System.out.print("Performance Task: ");
        double performanceTask = mainInput.nextDouble();
        double gbe =  (writtenWork * 0.20) + (performanceTask * 0.50);
        double esn =  (75 - gbe)/0.3;
        double hpe =  (100 * 0.3) + gbe;
        System.out.printf("Name: %s%n Written Work: %.2f%n Performance Task: %.2f%n Grade Before Exam: %.2f%n Exam Score Needed: %.2f%n Highest Possible Grade: %.2f%n ", user, writtenWork, performanceTask, gbe, esn, hpe);
        
        
        
    }
}
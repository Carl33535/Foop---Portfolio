import java.util.Scanner;

public class ReportCard{
    public static void main(String[] args){
        Scanner dre = new Scanner(System.in);
        String name = dre.nextLine();
        int first = dre.nextInt();
        dre.nextLine();
        int second = dre.nextInt();
        dre.nextLine();
        int third = dre.nextInt();
        dre.nextLine();
        int fourth = dre.nextInt();
        double average = (double) ( first + second + third + fourth)/4;
        System.out.printf("Name: %s%nAverage: %.2f%n", name, average);
        if (average >= 90) {
            System.out.println("Descriptor: Outstanding");
        } else if (average >= 85 && average < 90) {
            System.out.println("Descriptor: Very Satisfactory");
        }  else if (average >= 80 && average < 85) {
            System.out.println("Descriptor: Satisfactory");
        }  else if (average >= 75 && average < 80) {
            System.out.println("Descriptor: Fairly Satisfactory");
        } else {
            System.out.println("Descriptor: Did Not Meet Expectations");
        } if (average >= 75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        } if (average >= 98) {
            System.out.println("Honor: With Highest Honors");
        }  else if (average >= 95 && average < 98) {
            System.out.println("Honor: With High Honors");
        }  else if (average >= 90 && average < 95) {
            System.out.println("Honor: With Honors");
        }  else {
            System.out.println("Honor: None");
        }
        
    }
}
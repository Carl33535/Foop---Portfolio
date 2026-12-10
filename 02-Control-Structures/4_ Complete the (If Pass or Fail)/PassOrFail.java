import java.util.Scanner;

public class PassOrFail{
    public static void main(String[] args){
        Scanner mainInput = new Scanner(System.in);
        String name = mainInput.nextLine();
        int grade  = mainInput.nextInt();
        System.out.printf("Name: %s%nGrade: %d%n", name, grade);
        if (grade >= 75) {
            System.out.println("Remarks: Passed");
        } else {
            System.out.println("Remarks: Failed");
        }
        
    }
}
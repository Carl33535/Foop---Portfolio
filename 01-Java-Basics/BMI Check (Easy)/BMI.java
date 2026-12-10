import java.util.Scanner;

public class BMI{
    public static void main(String[] args){
        Scanner mainInput = new Scanner(System.in);
        String user = mainInput.nextLine();
        double kilog =  mainInput.nextDouble();
        double h = mainInput.nextDouble();
        double conversion = h * 0.01;
        double bmi = kilog / (conversion * conversion);
        boolean normal = bmi >= 18.5 && bmi < 25;
        System.out.printf("Name: %s%nWeight: %.2f kg%nHeight: %.2f m%nBMI: %.2f%nNormal BMI: %b%n", user, kilog, conversion, bmi, normal);
    }
}
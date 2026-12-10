import java.util.Scanner;

public class Workout{
     public static void main (String[] args) {
         Scanner input = new Scanner(System.in);
         String exercise = input.nextLine();
         int sets = input.nextInt();
         input.nextLine();
         int reps = input.nextInt();
         int total = 0;
         System.out.printf("Exercise: %s%n", exercise);
         for(int set = 1; set <= sets; set++){
             System.out.printf("%nSet %d: ", set);
             for (int rep = 1; rep <= reps; rep++){
                 System.out.printf("%3d", rep);
                 
             }
         }
         total = sets * reps;
         System.out.printf("%nTotal Reps: %d", total);
     }
}
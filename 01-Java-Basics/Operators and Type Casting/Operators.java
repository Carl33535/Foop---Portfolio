public class Operators{public static void main(String[] args) {
    int movie = 4000;
    int bobola = movie / 3600;
    int borgia = movie % 3600 / 60;
    int ernluis = movie % 3600 % 60;
    System.out.println(movie  + " seconds = " + bobola + " hr " + borgia + " min " + ernluis + " sec");
    
    
    int total = 85+90+78;
    double avg = (double) total/3 ;
    boolean ifEven = (movie % 2 == 0);
    System.out.println("Average of 85, 90, 78 " + avg);
    System.out.println("Is " + movie + " even? " + ifEven);
    
    
}
    
    
}
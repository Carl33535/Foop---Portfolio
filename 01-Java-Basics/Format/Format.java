public class Format{
    public static void main(String[] args){
        String mountain = "Mount Apo";
        int height = 2954;
        float heightFeet = 3.28084f;
        double conversion = height * heightFeet;
        System.out.printf("Mountain: %s%n Height: %d meters %n Height in feet: %.2f%n ",mountain,height,conversion);
    }
}
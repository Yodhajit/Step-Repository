import java.util.Scanner;
public class HeightConverter {
    public static void main(String[] args) {
        double cm;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the height in cm: ");
        cm = input.nextDouble();
        double inches = cm * 0.39;
        double foot = cm * 0.0328;
        System.out.println("Your Height in cm is " + cm + " while in feet is " + foot + " and inches is " + inches);
        input.close();
    }
}
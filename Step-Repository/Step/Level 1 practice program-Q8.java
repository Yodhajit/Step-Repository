import java.util.Scanner;
class Dist_convert {
    public static void main(String[] args){
        double km;
        Scanner input = new Scanner(System.in);
        km = input.nextInt();
        double miles = km * 0.62;
        System.out.println("The total miles is " + miles + " mile " + "for the given " + km + " km");
        input.close();

    }
}
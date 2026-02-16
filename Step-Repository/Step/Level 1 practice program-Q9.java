import java.util.Scanner;
class Fee_discount_input {
    public static void main(String[] args){
        int fee;
        int discount;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the fee: ");

        fee = input.nextInt();
        System.out.println("Enter the discount(%): ");
        discount = input.nextInt();
        int final_fee = fee - (fee * discount / 100);
        System.out.println("The discount amount is INR " + (fee * discount / 100) + " and final discounted fee is INR " + final_fee);
        input.close();
    }
}
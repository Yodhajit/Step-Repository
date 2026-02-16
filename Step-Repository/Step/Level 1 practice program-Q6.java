class fee_calc {
    public static void main(String[] arg) {
        int fee = 125000;
        int discount = fee/10;
        int discounted_fee = fee - discount;
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + discounted_fee);
    }
}
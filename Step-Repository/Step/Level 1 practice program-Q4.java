class moneycalc{
    public static void main(String[] args) {
        int cost_money = 129;
        int sell_price = 159;
        int profit = sell_price - cost_money;
        int profit_percentage = (profit * 100) / cost_money;
        System.out.println(" The Cost Price is " + cost_money + " INR and Selling Price is " + sell_price + " INR ");
        System.out.println(" The Profit is " + profit + " INR " + " and the Profit Percentage is " + profit_percentage + " % ");
    }
}
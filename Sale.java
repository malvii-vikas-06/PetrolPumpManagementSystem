public class Sale {
    private int billNo;
    private String fuelType;
    private double quantity;
    private double rate;
    private double totalAmount;

    public Sale(int billNo, String fuelType, double quantity, double rate) {
        this.billNo = billNo;
        this.fuelType = fuelType;
        this.quantity = quantity;
        this.rate = rate;
        this.totalAmount = calculateBill();
    }

    // Calculate total bill amount
    public double calculateBill() {
        return quantity * rate;
    }

    public int getBillNo() {
        return billNo;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getRate() {
        return rate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // Print customer receipt
    public void printBill() {
        System.out.println("\n---------- CUSTOMER BILL ----------");
        System.out.println("Bill No      : " + billNo);
        System.out.println("Fuel Type    : " + fuelType);
        System.out.println("Quantity     : " + quantity + " Litres");
        System.out.println("Rate         : Rs." + rate + " / Litre");
        System.out.println("Total Amount : Rs." + totalAmount);
        System.out.println("-----------------------------------");
    }

    // Print single-line summary for transaction history
    public void displayTransaction() {
        System.out.println("Bill #" + billNo + " | " + fuelType + " | "
                + quantity + " L | Rate: Rs." + rate + " | Total: Rs." + totalAmount);
    }
}
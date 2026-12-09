public class Sale {
    private int billNo;
    private String fuelType;
    private double quantity;
    private double rate;
    private double totalAmount;

    // Constructor
    public Sale(int billNo, String fuelType, double quantity, double rate) {
        this.billNo = billNo;
        this.fuelType = fuelType;
        this.quantity = quantity;
        this.rate = rate;
        totalAmount = calculateBill();
    }

    // Calculate bill
    public double calculateBill() {
        return quantity * rate;
    }

    // Get bill details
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

    // Print customer bill
    public void printBill() {
        System.out.println("\n----- CUSTOMER BILL -----");
        System.out.println("Bill No: " + billNo);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Quantity: " + quantity + " Litres");
        System.out.println("Rate: Rs." + rate);
        System.out.println("Total Amount: Rs." + totalAmount);
        System.out.println("-------------------------");
    }

    // Display transaction
    public void displayTransaction() {
        System.out.println("Bill No: " + billNo);
        System.out.println("Fuel: " + fuelType);
        System.out.println("Quantity: " + quantity + " L");
        System.out.println("Rate: Rs." + rate);
        System.out.println("Total: Rs." + totalAmount);
    }
}

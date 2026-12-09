public class Diesel extends Fuel {
    // Constructor passing Diesel values to parent Fuel class
    public Diesel(double stock, double pricePerLitre, double minStock) {
        super("Diesel", stock, pricePerLitre, minStock);
    }

    public void displayDieselInfo() {
        System.out.println("Fuel Type: " + getFuelType()
                + " | Available Stock: " + getStock() + " L"
                + " | Price: Rs." + getPricePerLitre() + "/L"
                + " | Min Limit: " + getMinStock() + " L");
    }
}
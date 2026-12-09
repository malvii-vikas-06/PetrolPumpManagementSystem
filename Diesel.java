
public class Diesel extends Fuel {

    // Constructor
    public Diesel(double stock, double price, double minStock) {
        super("Diesel", stock, price, minStock);
    }

    // Display diesel details
    public void displayDieselInfo() {
        System.out.println("Fuel Type: " + getFuelType());
        System.out.println("Available Stock: " + getStock() + " L");
        System.out.println("Price: Rs." + getPricePerLitre() + "/L");
        System.out.println("Minimum Stock: " + getMinStock() + " L");
    }
}


public class Petrol extends Fuel {

    // Constructor
    public Petrol(double stock, double price, double minStock) {
        super("Petrol", stock, price, minStock);
    }

    // Display petrol details
    public void displayPetrolInfo() {
        System.out.println("Fuel Type: " + getFuelType());
        System.out.println("Available Stock: " + getStock() + " L");
        System.out.println("Price: Rs." + getPricePerLitre() + "/L");
        System.out.println("Minimum Stock: " + getMinStock() + " L");
    }
}

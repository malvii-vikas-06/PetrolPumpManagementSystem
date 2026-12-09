public class Petrol extends Fuel {
    // Constructor passing Petrol values to parent Fuel class
    public Petrol(double stock, double pricePerLitre, double minStock) {
        super("Petrol", stock, pricePerLitre, minStock);
    }

    public void displayPetrolInfo() {
        System.out.println("Fuel Type: " + getFuelType()
                + " | Available Stock: " + getStock() + " L"
                + " | Price: Rs." + getPricePerLitre() + "/L"
                + " | Min Limit: " + getMinStock() + " L");
    }
}
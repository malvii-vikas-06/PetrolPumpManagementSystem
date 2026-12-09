
public class Fuel {
    private String fuelType;
    private double stock;
    private double pricePerLitre;
    private double minStock;

    // Constructor
    public Fuel(String fuelType, double stock, double pricePerLitre, double minStock) {
        this.fuelType = fuelType;
        this.stock = stock;
        this.pricePerLitre = pricePerLitre;
        this.minStock = minStock;
    }

    // Get fuel details
    public String getFuelType() {
        return fuelType;
    }

    public double getStock() {
        return stock;
    }

    public double getPricePerLitre() {
        return pricePerLitre;
    }

    public double getMinStock() {
        return minStock;
    }

    // Update stock
    public void setStock(double stock) {
        this.stock = stock;
    }

    // Update fuel price
    public void setPricePerLitre(double price) {
        pricePerLitre = price;
    }

    // Add fuel
    public void addStock(double quantity) {
        stock = stock + quantity;
    }

    // Remove fuel
    public void deductStock(double quantity) {
        stock = stock - quantity;
    }

    // Check low stock
    public boolean isLowStock() {
        if (stock <= minStock) {
            return true;
        } else {
            return false;
        }
    }
}

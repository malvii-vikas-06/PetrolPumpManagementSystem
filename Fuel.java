public class Fuel {
    private String fuelType;
    private double stock;
    private double pricePerLitre;
    private double minStock;

    // Constructor to initialize common fuel properties
    public Fuel(String fuelType, double stock, double pricePerLitre, double minStock) {
        this.fuelType = fuelType;
        this.stock = stock;
        this.pricePerLitre = pricePerLitre;
        this.minStock = minStock;
    }

    public String getFuelType() {
        return fuelType;
    }

    public double getStock() {
        return stock;
    }

    public void setStock(double stock) {
        this.stock = stock;
    }

    public double getPricePerLitre() {
        return pricePerLitre;
    }

    public void setPricePerLitre(double pricePerLitre) {
        this.pricePerLitre = pricePerLitre;
    }

    public double getMinStock() {
        return minStock;
    }

    public void setMinStock(double minStock) {
        this.minStock = minStock;
    }

    // Add purchased fuel to existing stock
    public void addStock(double quantity) {
        this.stock = this.stock + quantity;
    }

    // Deduct sold fuel from existing stock
    public void deductStock(double quantity) {
        this.stock = this.stock - quantity;
    }

    // Check if stock is at or below minimum limit
    public boolean isLowStock() {
        return this.stock <= this.minStock;
    }
}
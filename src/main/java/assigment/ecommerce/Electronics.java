package assigment.ecommerce;

public class Electronics extends Product {
    private String brand;
    private int warrantyMonths;

    public Electronics(String name, double price, int stockQuantity, String brand, int warrantyMonths) {
        super(name, price, stockQuantity);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }


    @Override
    public void displayInfo() {
        System.out.printf("Electronics: %s (ID: %d), Brand: %s, Price: %.2f, Guarantee: %d мес., Available: %d\n",
                getName(), getId(), brand, getPrice(), warrantyMonths, getStockQuantity());
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }
}

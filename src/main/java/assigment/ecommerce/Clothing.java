package assigment.ecommerce;

public class Clothing extends Product {
    private String size;
    private String color;

    public Clothing(String name, double price, int stockQuantity, String size, String color) {
        super(name, price, stockQuantity);
        this.size = size;
        this.color = color;
    }

    @Override
    public void displayInfo() {
        System.out.printf("Clothes: %s (ID: %d), Size: %s, Color: %s, Price: %.2f,Available: %d\n",
                getName(), getId(), size, color, getPrice(), getStockQuantity());
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
package assigment.ecommerce;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class Product {
    private static final AtomicInteger ID_COUNTER = new AtomicInteger(1);

    private final int id;
    private String name;
    private double price;
    private int stockQuantity;

    public Product(String name, double price, int stockQuantity) {
        this.id = ID_COUNTER.getAndIncrement();
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public abstract void displayInfo();

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
}
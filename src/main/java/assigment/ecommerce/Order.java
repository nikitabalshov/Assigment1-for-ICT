package assigment.ecommerce;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Order {
    private static final AtomicInteger ID_COUNTER = new AtomicInteger(500);

    private final int orderId;
    private final Customer customer;
    private final List<Product> products;
    private double totalAmount;

    public Order(Customer customer, List<Product> products) {
        this.orderId = ID_COUNTER.getAndIncrement();
        this.customer = customer;
        this.products = new ArrayList<>(products);
        calculateTotal();
    }

    public void calculateTotal() {
        this.totalAmount = products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public void printReceipt() {
        System.out.println("--- Order Receipt #" + orderId + " ---");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Products:");
        for (Product p : products) {
            System.out.printf("- %s (%.2f)\n", p.getName(), p.getPrice());
        }
        System.out.printf("Total amount: %.2f\n", totalAmount);
        System.out.println("-------------------------");
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public double getTotalAmount() { return totalAmount; }
}
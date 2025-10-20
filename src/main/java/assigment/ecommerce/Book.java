package assigment.ecommerce;

public class Book extends Product {
    private String author;
    private String isbn;

    public Book(String name, double price, int stockQuantity, String author, String isbn) {
        super(name, price, stockQuantity);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public void displayInfo() {
        System.out.printf("Book: %s (ID: %d), Author: %s, Price: %.2f, In stock: %d\n",
                getName(), getId(), author, getPrice(), getStockQuantity());
    }
}
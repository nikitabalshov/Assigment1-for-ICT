package assigment.ecommerce;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ECommerceSystem {
    private final List<User> users = new ArrayList<>();
    private final List<Product> products = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public ECommerceSystem() {
        // Initial data setup
        addUser(new Customer("Alice Johnson", "alice@shop.com", "123"));
        addUser(new Employee("Bob Smith", "bob@shop.com", "admin"));

        // Products (Names and specific attributes translated)
        addProduct(new Book("Java Fundamentals", 1500.0, 10, "K. Horstmann", "111-222"));
        addProduct(new Electronics("Smartphone X", 35000.0, 5, "TechCo", 12));
        addProduct(new Clothing("T-shirt", 1200.0, 25, "L", "Blue"));
    }


    public void addUser(User user) {
        users.add(user);
        System.out.println("User " + user.getName() + " (" + user.getRole() + ") added.");
    }

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product " + product.getName() + " (ID: " + product.getId() + ") added.");
    }

    public void listProducts() {
        System.out.println("\n--- Product List ---");
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product p : products) {
            p.displayInfo();
        }
        System.out.println("--------------------");
    }

    public void viewAllOrders() {
        System.out.println("\n--- All Orders List ---");
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        for (Order o : orders) {
            System.out.printf("Order #%d from %s. Total: %.2f\n", o.getOrderId(), o.getCustomer().getName(), o.getTotalAmount());
        }
        System.out.println("---------------------------");
    }


    public void placeOrder(Customer customer) {
        List<Product> cart = new ArrayList<>();
        listProducts();

        System.out.println("\nEnter product ID to add to cart (0 to checkout):");

        while (true) {
            System.out.print("Product ID (0 to checkout): ");
            try {
                final int itemIdToBuy = Integer.parseInt(scanner.nextLine());

                if (itemIdToBuy == 0) break;

                Product selected = products.stream()
                        .filter(p -> p.getId() == itemIdToBuy && p.getStockQuantity() > 0)
                        .findFirst()
                        .orElse(null);

                if (selected != null) {
                    cart.add(selected);
                    selected.setStockQuantity(selected.getStockQuantity() - 1);
                    System.out.println(selected.getName() + " added to cart.");
                } else {
                    System.out.println("Product with this ID was not found, or is out of stock. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

        if (!cart.isEmpty()) {
            Order newOrder = new Order(customer, cart);
            orders.add(newOrder);
            System.out.println("\n✅ Order placed successfully!");
            newOrder.printReceipt();
        } else {
            System.out.println("Cart is empty. Order not placed.");
        }
    }


    public void startConsole() {
        System.out.println("--- Welcome to the E-Commerce System ---");
        User currentUser = null;

        while (currentUser == null) {
            System.out.println("\nEnter your email to login:");
            String email = scanner.nextLine();
            System.out.println("Enter password:");
            String password = scanner.nextLine();

            currentUser = users.stream()
                    .filter(u -> u.getEmail().equals(email) && u.getPassword().equals(password))
                    .findFirst()
                    .orElse(null);

            if (currentUser == null) {
                System.out.println("Invalid email or password. Please try again.");
            }
        }

        System.out.println("Logged in as " + currentUser.getRole() + ": " + currentUser.getName());

        if (currentUser instanceof Employee) {
            employeeMenu((Employee) currentUser);
        } else if (currentUser instanceof Customer) {
            customerMenu((Customer) currentUser);
        }
    }

    private void customerMenu(Customer customer) {
        String choice;
        do {
            System.out.println("\n--- CUSTOMER MENU (" + customer.getName() + ") ---");
            System.out.println("1. View all products");
            System.out.println("2. Place new order");
            System.out.println("0. Log out");
            System.out.print("Select action: ");

            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    listProducts();
                    break;
                case "2":
                    placeOrder(customer);
                    break;
                case "0":
                    System.out.println("Logging out. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (!choice.equals("0"));
    }

    private void employeeMenu(Employee employee) {
        String choice;
        do {
            System.out.println("\n--- EMPLOYEE MENU (" + employee.getName() + ") ---");
            System.out.println("1. View all products");
            System.out.println("2. View all orders");
            System.out.println("3. Add new product");
            System.out.println("0. Log out");
            System.out.print("Select action: ");

            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    listProducts();
                    break;
                case "2":
                    viewAllOrders();
                    break;
                case "3":
                    Product newProduct = createProduct();
                    if (newProduct != null) {
                        addProduct(newProduct);
                    }
                    break;
                case "0":
                    System.out.println("Logging out. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (!choice.equals("0"));
    }

    private Product createProduct() {
        System.out.println("\n--- ADDING PRODUCT ---");
        System.out.println("Select product type:");
        System.out.println("1. Book");
        System.out.println("2. Electronics");
        System.out.println("3. Clothing");
        System.out.print("Your choice: ");
        String typeChoice = scanner.nextLine();

        try {
            System.out.print("Enter name: ");
            String name = scanner.nextLine();
            System.out.print("Enter price: ");
            double price = Double.parseDouble(scanner.nextLine());
            System.out.print("Enter stock quantity: ");
            int stock = Integer.parseInt(scanner.nextLine());

            switch (typeChoice) {
                case "1":
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    return new Book(name, price, stock, author, isbn);

                case "2":
                    System.out.print("Enter brand: ");
                    String brand = scanner.nextLine();
                    System.out.print("Enter warranty in months: ");
                    int warranty = Integer.parseInt(scanner.nextLine());
                    return new Electronics(name, price, stock, brand, warranty);

                case "3":
                    System.out.print("Enter size (e.g., M, L): ");
                    String size = scanner.nextLine();
                    System.out.print("Enter color: ");
                    String color = scanner.nextLine();
                    return new Clothing(name, price, stock, size, color);

                default:
                    System.out.println("Invalid product type.");
                    return null;
            }
        } catch (NumberFormatException e) {
            System.out.println("Input error: Price or quantity must be numbers.");
            return null;
        }
    }

    public static void main(String[] args) {
        ECommerceSystem system = new ECommerceSystem();
        system.startConsole();
    }
}
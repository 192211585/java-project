import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Price: $" + price;
    }
}

public class ShoppingCart {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Product> cart = new ArrayList<>();
    static HashMap<Integer, Product> store = new HashMap<>();

    public static void main(String[] args) {
        addSampleProducts();
        int choice;
        do {
            System.out.println("\n--- Online Shopping Cart ---");
            System.out.println("1. View Store Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> viewStoreProducts();
                case 2 -> addToCart();
                case 3 -> viewCart();
                case 4 -> checkout();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addSampleProducts() {
        store.put(1, new Product(1, "T-shirt", 499.99));
        store.put(2, new Product(2, "Jeans", 999.99));
        store.put(3, new Product(3, "Sneakers", 1999.99));
    }

    static void viewStoreProducts() {
        System.out.println("\nAvailable Products:");
        for (Product p : store.values()) {
            System.out.println(p);
        }
    }

    static void addToCart() {
        System.out.print("Enter product ID to add to cart: ");
        int id = scanner.nextInt();
        Product p = store.get(id);
        if (p != null) {
            cart.add(p);
            System.out.println("Added to cart: " + p.name);
        } else {
            System.out.println("Product ID not found.");
        }
    }

    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            System.out.println("\nItems in Cart:");
            for (Product p : cart) {
                System.out.println(p);
            }
        }
    }

    static void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        double total = 0;
        for (Product p : cart) {
            total += p.price;
        }
        System.out.printf("Total amount: $%.2f\n", total);
        cart.clear();
        System.out.println("Checkout successful. Thank you for shopping!");
    }
}

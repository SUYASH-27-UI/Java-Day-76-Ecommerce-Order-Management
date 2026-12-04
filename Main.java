import java.util.ArrayList;
import java.util.Scanner;

class Product {
    int id;
    String name;
    double price;
    int stock;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}

class CartItem {
    Product product;
    int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}

public class Main {

    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<CartItem> cart = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static void initializeProducts() {
        products.add(new Product(101, "Laptop", 45000, 5));
        products.add(new Product(102, "Mouse", 500, 20));
        products.add(new Product(103, "Keyboard", 1200, 10));
        products.add(new Product(104, "Monitor", 8500, 8));
    }

    static Product findProduct(int id) {
        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }

        return null;
    }

    static void showProducts() {
        System.out.println("\n--- AVAILABLE PRODUCTS ---");

        for (Product p : products) {
            System.out.println(
                p.id + " | " + p.name +
                " | Rs. " + p.price +
                " | Stock: " + p.stock
            );
        }
    }

    static void addToCart() {
        showProducts();

        System.out.print("\nEnter product ID: ");
        int id = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        int currentQuantity = 0;

        for (CartItem item : cart) {
            if (item.product.id == id) {
                currentQuantity = item.quantity;
                break;
            }
        }

        if (currentQuantity + quantity > p.stock) {
            System.out.println("Not enough stock available!");
            return;
        }

        boolean found = false;

        for (CartItem item : cart) {
            if (item.product.id == id) {
                item.quantity += quantity;
                found = true;
                break;
            }
        }

        if (!found) {
            cart.add(new CartItem(p, quantity));
        }

        System.out.println("Product added to cart!");
    }

    static double calculateTotal() {
        double total = 0;

        for (CartItem item : cart) {
            total += item.product.price * item.quantity;
        }

        return total;
    }

    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("\n--- SHOPPING CART ---");

        for (CartItem item : cart) {
            System.out.println(
                item.product.name +
                " | Quantity: " + item.quantity +
                " | Total: Rs. " +
                item.product.price * item.quantity
            );
        }

        System.out.printf("Grand Total: Rs. %.2f%n",
                          calculateTotal());
    }

    static void placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        // Validate all stock before changing inventory.
        for (CartItem item : cart) {
            if (item.quantity > item.product.stock) {
                System.out.println(
                    "Stock changed. Please update your cart."
                );
                return;
            }
        }

        double total = calculateTotal();

        for (CartItem item : cart) {
            item.product.stock -= item.quantity;
        }

        System.out.println("\n===== ORDER CONFIRMED =====");

        viewCart();

        System.out.printf("Amount Paid: Rs. %.2f%n", total);

        cart.clear();

        System.out.println("Thank you for shopping!");
    }

    public static void main(String[] args) {

        initializeProducts();

        int choice;

        do {
            System.out.println("\n===== E-COMMERCE SYSTEM =====");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Place Order");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    showProducts();
                    break;

                case 2:
                    addToCart();
                    break;

                case 3:
                    viewCart();
                    break;

                case 4:
                    placeOrder();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}

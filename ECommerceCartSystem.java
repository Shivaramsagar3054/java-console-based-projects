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
}

class CartItem {
    Product product;
    int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}

public class ECommerceCartSystem {

    static List<Product> catalog = new ArrayList<>();
    static List<CartItem> cart = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Product Catalog
        catalog.add(new Product(1, "Laptop", 50000));
        catalog.add(new Product(2, "Phone", 20000));
        catalog.add(new Product(3, "Headphones", 2000));

        while (true) {
            System.out.println("\n===== E-Commerce Cart System =====");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. Remove from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewProducts();
                    break;

                case 2:
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    addToCart(id, qty);
                    break;

                case 3:
                    System.out.print("Enter product ID to remove: ");
                    int removeId = sc.nextInt();
                    removeFromCart(removeId);
                    break;

                case 4:
                    viewCart();
                    break;

                case 5:
                    checkout();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void viewProducts() {
        System.out.println("\n--- Product Catalog ---");
        for (Product p : catalog) {
            System.out.println(p.id + ". " + p.name + " - ₹" + p.price);
        }
    }

    static void addToCart(int id, int qty) {
        for (Product p : catalog) {
            if (p.id == id) {
                cart.add(new CartItem(p, qty));
                System.out.println("Added to cart!");
                return;
            }
        }
        System.out.println("Product not found!");
    }

    static void removeFromCart(int id) {
        Iterator<CartItem> it = cart.iterator();
        while (it.hasNext()) {
            CartItem item = it.next();
            if (item.product.id == id) {
                it.remove();
                System.out.println("Removed from cart!");
                return;
            }
        }
        System.out.println("Item not found in cart!");
    }

    static void viewCart() {
        double total = 0;
        System.out.println("\n--- Cart ---");
        for (CartItem item : cart) {
            double cost = item.product.price * item.quantity;
            total += cost;
            System.out.println(item.product.name + " x " + item.quantity + " = ₹" + cost);
        }
        System.out.println("Total: ₹" + total);
    }

    static void checkout() {
        double total = 0;

        for (CartItem item : cart) {
            total += item.product.price * item.quantity;
        }

        // Apply discount
        if (total > 50000) {
            total *= 0.9; // 10% discount
            System.out.println("🎉 10% discount applied!");
        }

        System.out.println("Final Amount: ₹" + total);
        System.out.println("Order placed successfully!");

        cart.clear(); // empty cart after checkout
    }
}
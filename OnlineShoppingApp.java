import java.util.Scanner;

public class OnlineShoppingApp {
    private Shop shop;
    private User currentUser;
    private Scanner scanner;

    // Hardcoded owner credentials
    private static final String OWNER_USERNAME = "owner";
    private static final String OWNER_PASSWORD = "1234";

    public OnlineShoppingApp() {
        scanner = new Scanner(System.in);
        initializeShop();
    }

    private void initializeShop() {
        shop = new Shop("TechMart Online");
        
        // Add products dynamically – silent
        shop.addProduct(new Product(1, "Laptop", 999.99, 10));
        shop.addProduct(new Product(2, "Smartphone", 699.99, 15));
        shop.addProduct(new Product(3, "Headphones", 149.99, 25));
        shop.addProduct(new Product(4, "Keyboard", 79.99, 30));
        shop.addProduct(new Product(5, "Mouse", 49.99, 40));
        shop.addProduct(new Product(6, "Monitor", 299.99, 12));
        shop.addProduct(new Product(7, "Tablet", 499.99, 20));
        shop.addProduct(new Product(8, "Webcam", 89.99, 18));
    }

    private void initializeUser() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();
        currentUser = new User(1, name, email);
        System.out.println("\nWelcome, " + name + "!\n");
    }

    // ========== APP ENTRY ==========
    public void run() {
        boolean appRunning = true;

        while (appRunning) {
            System.out.println("========================================");
            System.out.println("      " + shop.getName() + " - Main Menu");
            System.out.println("========================================");
            System.out.println("1. Customer Cart");
            System.out.println("2. Owner Cart (Manage Products)");
            System.out.println("3. Exit");
            System.out.println("========================================");

            int mode = getIntInput("Enter your choice: ");

            switch (mode) {
                case 1:
                    initializeUser();
                    runCustomerMenu();
                    break;
                case 2:
                    if (ownerLogin()) {
                        runOwnerMenu();
                    } else {
                        System.out.println("Returning to main menu...\n");
                    }
                    break;
                case 3:
                    appRunning = false;
                    System.out.println("\nThank you for using TechMart Online! Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        scanner.close();
    }

    // ========== OWNER LOGIN ==========
    private boolean ownerLogin() {
        System.out.println("\n========== OWNER LOGIN ==========");
        for (int attempts = 1; attempts <= 3; attempts++) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            if (username.equals(OWNER_USERNAME) && password.equals(OWNER_PASSWORD)) {
                System.out.println("Login successful!\n");
                return true;
            } else {
                System.out.println("Invalid credentials! Attempts left: " + (3 - attempts));
            }
        }
        System.out.println("Too many failed attempts.\n");
        return false;
    }

    // ========== CUSTOMER MODE ==========
    private void runCustomerMenu() {
        boolean running = true;

        while (running) {
            displayCustomerMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    viewProducts();
                    break;
                case 2:
                    addProductToCart();
                    break;
                case 3:
                    removeProductFromCart();
                    break;
                case 4:
                    viewCart();
                    break;
                case 5:
                    checkout();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nExiting Customer Cart... Returning to main menu.\n");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void displayCustomerMenu() {
        System.out.println("========================================");
        System.out.println("    " + shop.getName() + " - Customer Cart");
        System.out.println("========================================");
        System.out.println("1. View Products");
        System.out.println("2. Add Product to Cart");
        System.out.println("3. Remove Product from Cart");
        System.out.println("4. View Cart");
        System.out.println("5. Checkout");
        System.out.println("6. Back to Main Menu");
        System.out.println("========================================");
    }

    private void viewProducts() {
        shop.viewProducts();
    }

    private void addProductToCart() {
        shop.viewProducts();
        int productId = getIntInput("Enter Product ID to add: ");
        Product product = shop.getProductById(productId);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        int quantity = getIntInput("Enter quantity: ");
        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        currentUser.getCart().addProduct(product, quantity);
    }

    private void removeProductFromCart() {
        currentUser.getCart().viewCart();
        if (currentUser.getCart().isEmpty()) {
            return;
        }

        int productId = getIntInput("Enter Product ID to remove: ");
        currentUser.getCart().removeProduct(productId);
    }

    private void viewCart() {
        currentUser.getCart().viewCart();
    }

    private void checkout() {
        Cart cart = currentUser.getCart();
        
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty! Add products before checkout.");
            return;
        }

        cart.viewCart();
        System.out.print("Confirm checkout? (yes/no): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            // Update stock for all items
            for (CartItem item : cart.getItems()) {
                item.getProduct().reduceStock(item.getQuantity());
            }

            System.out.println("\n========== ORDER CONFIRMATION ==========");
            System.out.println("Order placed successfully!");
            System.out.println("User: " + currentUser.getName());
            System.out.println("Email: " + currentUser.getEmail());
            System.out.printf("Total Amount Paid: $%.2f\n", cart.getTotalAmount());
            System.out.println("Your order will be delivered soon!");
            System.out.println("========================================\n");

            cart.clear();
        } else {
            System.out.println("Checkout cancelled!");
        }
    }

    // ========== OWNER MODE ==========
    private void runOwnerMenu() {
        boolean running = true;

        while (running) {
            displayOwnerMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    shop.viewProducts();
                    break;
                case 2:
                    addNewProductAsOwner();
                    break;
                case 3:
                    removeProductAsOwner();
                    break;
                case 4:
                    updateProductStockAsOwner();
                    break;
                case 5:
                    changeProductNameAsOwner();
                    break;
                case 6:
                    changeProductPriceAsOwner();
                    break;
                case 7:
                    running = false;
                    System.out.println("\nExiting Owner Cart... Returning to main menu.\n");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void displayOwnerMenu() {
        System.out.println("========================================");
        System.out.println("    " + shop.getName() + " - Owner Cart");
        System.out.println("========================================");
        System.out.println("1. View Products");
        System.out.println("2. Add New Product");
        System.out.println("3. Remove Product");
        System.out.println("4. Update Product Stock");
        System.out.println("5. Change Product Name");
        System.out.println("6. Change Product Price");
        System.out.println("7. Back to Main Menu");
        System.out.println("========================================");
    }

    private void addNewProductAsOwner() {
        int id = getIntInput("Enter new Product ID: ");

        if (shop.getProductById(id) != null) {
            System.out.println("Product ID already exists! Choose a different ID.");
            return;
        }

        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter product price: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! Enter product price: ");
            scanner.next();
        }
        double price = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        int stock = getIntInput("Enter initial stock quantity: ");

        Product newProduct = new Product(id, name, price, stock);
        shop.addProduct(newProduct);
        System.out.println("Product added to shop!");
    }

    private void removeProductAsOwner() {
        shop.viewProducts();
        int id = getIntInput("Enter Product ID to remove: ");

        if (shop.removeProductById(id)) {
            System.out.println("Product removed successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    private void updateProductStockAsOwner() {
        shop.viewProducts();
        int id = getIntInput("Enter Product ID to update stock: ");
        Product product = shop.getProductById(id);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        int newStock = getIntInput("Enter new stock quantity: ");
        if (newStock < 0) {
            System.out.println("Stock cannot be negative!");
            return;
        }

        if (shop.updateProductStock(id, newStock)) {
            System.out.println("Stock updated successfully!");
        } else {
            System.out.println("Failed to update stock!");
        }
    }

    private void changeProductNameAsOwner() {
        shop.viewProducts();
        int id = getIntInput("Enter Product ID to change name: ");
        Product product = shop.getProductById(id);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter new product name: ");
        String newName = scanner.nextLine();

        if (shop.updateProductName(id, newName)) {
            System.out.println("Product name updated successfully!");
        } else {
            System.out.println("Failed to update product name!");
        }
    }

    private void changeProductPriceAsOwner() {
        shop.viewProducts();
        int id = getIntInput("Enter Product ID to change price: ");
        Product product = shop.getProductById(id);

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Enter new product price: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input! Enter new product price: ");
            scanner.next();
        }
        double newPrice = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        if (shop.updateProductPrice(id, newPrice)) {
            System.out.println("Product price updated successfully!");
        } else {
            System.out.println("Failed to update product price!");
        }
    }

    // ========== INPUT HELPER ==========
    private int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! " + prompt);
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return input;
    }

    // ========== MAIN ==========
    public static void main(String[] args) {
        OnlineShoppingApp app = new OnlineShoppingApp();
        app.run();
    }
}

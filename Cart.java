import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addProduct(Product product, int quantity) {
        if (product.getStock() < quantity) {
            System.out.println("Insufficient stock! Available: " + product.getStock());
            return;
        }

        for (CartItem item : items) {
            if (item.getProduct().getId() == product.getId()) {
                int newQuantity = item.getQuantity() + quantity;
                if (product.getStock() < newQuantity) {
                    System.out.println("Insufficient stock! Available: " + product.getStock());
                    return;
                }
                item.setQuantity(newQuantity);
                System.out.println("Updated quantity in cart!");
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        System.out.println("Product added to cart!");
    }

    public void removeProduct(int productId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProduct().getId() == productId) {
                items.remove(i);
                System.out.println("Product removed from cart!");
                return;
            }
        }
        System.out.println("Product not found in cart!");
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.println("\n========== YOUR CART ==========");
        for (CartItem item : items) {
            System.out.println(item);
        }
        System.out.println("===============================");
        System.out.printf("Total Amount: $%.2f\n", getTotalAmount());
        System.out.println("===============================\n");
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public List<CartItem> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
import java.util.ArrayList;
import java.util.List;

public class Shop {
    private String name;
    private List<Product> products;

    public Shop(String name) {
        this.name = name;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public boolean removeProductById(int id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean updateProductStock(int id, int newStock) {
        Product p = getProductById(id);
        if (p != null) {
            p.setStock(newStock);
            return true;
        }
        return false;
    }

    // NEW – change name
    public boolean updateProductName(int id, String newName) {
        Product p = getProductById(id);
        if (p != null) {
            p.setName(newName);
            return true;
        }
        return false;
    }

    // NEW – change price
    public boolean updateProductPrice(int id, double newPrice) {
        Product p = getProductById(id);
        if (p != null) {
            p.setPrice(newPrice);
            return true;
        }
        return false;
    }

    public void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        System.out.println("\n========== AVAILABLE PRODUCTS ==========");
        for (Product product : products) {
            System.out.println(product);
        }
        System.out.println("========================================\n");
    }

    public Product getProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public String getName() { 
        return name; 
    }
}

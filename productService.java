import java.util.HashMap;
class productService {
    static HashMap<String, Product> products = new HashMap<>();
    public static void addProduct(String id, String name, int price, int stock) {
        if (products.containsKey(id)) {
            System.out.println("Product already exists!");
            return;
        }
        products.put(id, new Product(id, name, price, stock));
        System.out.println("Product added!");
    }
    public static void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product p : products.values()) {
            System.out.println("ID: " + p.id +
                    ", Name: " + p.name +
                    ", Price: " + p.price +
                    ", Stock: " + p.stock);
        }
    }
}
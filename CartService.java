import java.util.HashMap;
class CartService {
    static HashMap<String, HashMap<String, Integer>> carts = new HashMap<>();
    public static void addToCart(String user, String productId, int qty) {
        if (!productService.products.containsKey(productId)) {
            System.out.println("Product does not exist!");
            return;
        }
        Product p = productService.products.get(productId);
        if (p.stock < qty) {
            System.out.println("Not enough stock!");
            return;
        }
        p.stock -= qty;
        carts.putIfAbsent(user, new HashMap<>());
        HashMap<String, Integer> userCart = carts.get(user);
        userCart.put(productId, userCart.getOrDefault(productId, 0) + qty);
        System.out.println("Added to cart & stock reserved!");
    }
    public static void viewCart(String user) {
        if (!carts.containsKey(user)) {
            System.out.println("Cart is empty.");
            return;
        }
        HashMap<String, Integer> userCart = carts.get(user);
        for (String pid : userCart.keySet()) {
            int qty = userCart.get(pid);
            System.out.println("Product ID: " + pid + ", Quantity: " + qty);
        }
    }
    public static HashMap<String, Integer> getUserCart(String user) {
        return carts.get(user);
    }
    

   public static void removeFromCart(String user, String productId, int qty) {
    HashMap<String, Integer> userCart = getUserCart(user);

    if (userCart == null) {  // <-- ADD THIS
        System.out.println("Cart is empty for user: " + user);
        return;
    }

    if (!userCart.containsKey(productId)) {
        System.out.println("Product not in cart.");
        return;
    }

    int currentQty = userCart.get(productId);

    if (qty >= currentQty) {
        userCart.remove(productId);
    } else {
        userCart.put(productId, currentQty - qty);
    }

    System.out.println("Removed from cart!");
}
   // return carts.getOrDefault(user, new HashMap<>());
//}
}
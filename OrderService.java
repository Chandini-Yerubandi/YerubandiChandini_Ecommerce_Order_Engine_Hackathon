import java.util.*;
class OrderService {
    static ArrayList<Order> orders = new ArrayList<>();
    public static void placeOrder(String user) {
        HashMap<String, Integer> cart = CartService.getUserCart(user);
        if (cart == null || cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }
        int total = 0;
        for (String pid : cart.keySet()) {
            int qty = cart.get(pid);
            Product p = productService.products.get(pid);
            total += qty * p.price;
        }
        System.out.println("Total amount: " + total);
        System.out.println("Processing payment...");
        boolean success = new Random().nextBoolean();
        if (success) {
            System.out.println("Payment successful!");
            System.out.println("Order placed!");
            orders.add(new Order(user, total, "PAID"));
            CartService.carts.remove(user);
        } else {
            System.out.println("Payment failed! Rolling back...");
            for (String pid : cart.keySet()) {
                int qty = cart.get(pid);
                Product p = productService.products.get(pid);
                p.stock += qty;
            }
            orders.add(new Order(user, total, "FAILED"));
            CartService.carts.remove(user);
            System.out.println("Stock restored!");
        }
    }
    public static void viewOrder(String user) {
        boolean found = false;
        for (Order o : orders) {
            if (o.user.equals(user)) {
                System.out.println("User: " + o.user +
                        ", Total: " + o.total +
                        ", Status: " + o.status);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No orders found.");
        }
    }
    public static void removeFromCart(String user, String productId, int qty) {

    if (!CartService.carts.containsKey(user)) {
        System.out.println("Cart is empty.");
        return;
    }

    HashMap<String, Integer> userCart = CartService.getUserCart(user);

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

    // 🔁 Restore stock
    Product p = productService.products.get(productId);
    p.stock += qty;

    System.out.println("Removed from cart & stock restored!");
}
public static void cancelOrder(String user) {

    for (Order o : orders) {

        if (o.user.equals(user) && o.status.equals("PAID")) {

            o.status = "CANCELLED";

            System.out.println("Order cancelled!");

            return;
        }
    }

    System.out.println("No paid order found to cancel.");
}
}
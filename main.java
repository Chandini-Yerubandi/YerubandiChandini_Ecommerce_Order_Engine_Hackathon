import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Add to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Place Order");
            System.out.println("6. View Order");
            System.out.println("7. Remove from cart ");
            System.out.println("8. Cancel Order");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); 
            if (choice == 1) {
                System.out.print("Enter Product ID: ");
                String id = sc.nextLine();
                System.out.print("Enter Product Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Product Price: ");
                int price = sc.nextInt();
                System.out.print("Enter Product Stock: ");
                int stock = sc.nextInt();
                productService.addProduct(id, name, price, stock);
            } else if (choice == 2) {
                productService.viewProducts();
            } else if (choice == 0) {
                System.out.println("Exit");
                break;
            }
                else if (choice == 3) {
                System.out.print("Enter Username: ");
                String user = sc.nextLine();
                System.out.print("Enter Product ID: ");
                String pid = sc.nextLine();
                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();
                CartService.addToCart(user, pid, qty);
                }
                else if (choice == 4) {
                 System.out.print("Enter Username: ");
                String user = sc.nextLine();
                CartService.viewCart(user);
                }
                else if (choice == 5) {
                 System.out.print("Enter Username: ");
                String user = sc.nextLine();
                OrderService.placeOrder(user);
                }
                else if (choice == 6) {
                 System.out.print("Enter Username: ");
                String user = sc.nextLine();
                OrderService.viewOrder(user);
                }
                else if (choice == 7) {
                System.out.print("Enter Username: ");
                String user = sc.nextLine();

                System.out.print("Enter Product ID: ");
                String productId = sc.nextLine();

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();

                CartService.removeFromCart(user, productId, qty);
                }
                else if (choice == 8) {
                 System.out.print("Enter Username: ");
                String user = sc.nextLine();
                OrderService.cancelOrder(user);
                }

             else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}

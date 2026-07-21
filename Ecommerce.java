import java.util.*;
public class Ecommerce {
    public static void main(String[] args) {
        String[] products = {"Laptop", "Mobile"};
        ArrayList<String> cart = new ArrayList<>();
        try {
            cart.add(products[0]);
            cart.add(products[1]);
            System.out.println("Cart: " + cart);
            cart.remove("Mobile");
            System.out.println("After Remove: " + cart);
            System.out.println("Product: " + cart.get(2));
            Collections.sort(cart);
            System.out.println("Sorted: " + cart);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
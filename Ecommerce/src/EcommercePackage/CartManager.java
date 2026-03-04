package EcommercePackage;

import java.util.HashMap;
import java.util.Map;

public class CartManager {
    // Map stores: Key = Product, Value = Quantity
    private Map<Product, Integer> cartItems;

    public CartManager() {
        this.cartItems = new HashMap<>();
    }

    // 1. Add or Update Product in Cart
    public void addToCart(Product product, int qty) {
        if (cartItems.containsKey(product)) {
            // If already exists, add to existing quantity
            int existingQty = cartItems.get(product);
            cartItems.put(product, existingQty + qty);
            System.out.println("Updated " + product.getProductName() + " quantity to: " + (existingQty + qty));
        } else {
            // New entry
            cartItems.put(product, qty);
            System.out.println("Added " + product.getProductName() + " to cart.");
        }
    }

    // 2. Remove Product entirely
    public void removeFromCart(Product product) {
        cartItems.remove(product);
        System.out.println(product.getProductName() + " removed from cart.");
    }

    // 3. Calculate Total Price
    public double calculateTotal() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    // 4. Display Cart
    public void displayCart() {
        System.out.println("\n--- Your Shopping Cart ---");
        if (cartItems.isEmpty()) {
            System.out.println("Cart is empty!");
        } else {
            for (Product p : cartItems.keySet()) {
                System.out.println(p.getProductName() + " | Qty: " + cartItems.get(p) + " | Subtotal: ₹" + (p.getPrice() * cartItems.get(p)));
            }
            System.out.println("TOTAL PAYABLE: ₹" + calculateTotal());
        }
        System.out.println("--------------------------\n");
    }
}
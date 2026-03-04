package EcommercePackage;

public class EcommerceApp {
    public static void main(String[] args) {
        // 1. Create Products
        Product p1 = new Product(501, "Nike Shoes", 2999.0);
        Product p2 = new Product(502, "Fastrack Watch", 1500.0);
        Product p3 = new Product(503, "Cotton T-Shirt", 799.0);

        // 2. Initialize Cart
        CartManager myCart = new CartManager();

        // 3. Add items
        myCart.addToCart(p1, 1); // 1 pair of shoes
        myCart.addToCart(p2, 1); // 1 watch
        
        // 4. Update quantity (User adds another T-shirt later)
        myCart.addToCart(p3, 1);
        myCart.addToCart(p3, 2); // Adding 2 more of the same T-shirt

        // 5. Show final bill
        myCart.displayCart();

        // 6. Remove an item
        myCart.removeFromCart(p2);
        myCart.displayCart();
    }
}

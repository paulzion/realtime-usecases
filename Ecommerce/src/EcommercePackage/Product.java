package EcommercePackage;

import java.util.Objects;

public class Product {
	private int productId;
	private String productName;
	private double price;
	public Product (int productId, String productName, double price) {
		this.productId = productId;
		this.productName = productName;
		this.price = price;
		
	}

	public int getProductId() { return productId;
	}
	public String getProductName() { return productName;
	}
	public double getPrice() { return price; 
	
	}
	@Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return productId == product.productId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }

    @Override
    public String toString() {
        return productName + " (₹" + price + ")";
    }
}

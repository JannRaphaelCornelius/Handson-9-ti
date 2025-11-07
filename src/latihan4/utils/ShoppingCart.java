package latihan4.utils;

import latihan4.product.Product;
import latihan4.customer.Customer;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private Customer customer;
    private List<CartItem> items;

    public ShoppingCart(Customer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
    }

    public void addItem(Product product, int quantity) {
        // PERBAIKAN: Menggunakan getStok()
        if (product.isAvailable() && product.getStok() >= quantity) {
            items.add(new CartItem(product, quantity));
            product.updateStock(-quantity); // Kurangi stok
            System.out.printf("Added %d x %s to cart.\n", quantity, product.getName());
        } else {
            System.out.println("Error: Cannot add " + product.getName() + ". Insufficient stock.");
        }
    }

    public double calculateSubtotal() {
        double subtotal = 0;
        for (CartItem item : items) {
            subtotal += item.calculateSubtotal();
        }
        return subtotal;
    }

    public double calculateDiscount() {
        return calculateSubtotal() * customer.getDiscountPercentage();
    }

    public double calculateTotal() {
        return calculateSubtotal() - calculateDiscount();
    }

    public void displayCart() {
        System.out.println("Customer: " + customer.getName() + " (Discount: " + String.format("%.0f%%", customer.getDiscountPercentage() * 100) + ")");
        System.out.println("--- Cart Items ---");
        for (CartItem item : items) {
            Product p = item.getProduct();
            System.out.printf("- %d x %s (ID: %s) @ Rp %,.0f = Rp %,.0f\n",
                    item.getQuantity(), p.getName(), p.getId(), p.getPrice(), item.calculateSubtotal());
        }
        System.out.println("--------------------");
        System.out.printf("Subtotal: Rp %,.0f\n", calculateSubtotal());
        System.out.printf("Discount: Rp %,.0f\n", calculateDiscount());
        System.out.printf("**Total Price (before shipping): Rp %,.0f**\n", calculateTotal());
    }

    public List<CartItem> getItems() {
        return items;
    }
}
package latihan4;

import latihan4.product.*;
import latihan4.customer.*;
import latihan4.payment.*;
import latihan4.shipping.*;
import latihan4.utils.*;

public class ECommerceSystemPractice {
    public static void main(String[] args) {
        /*
         * COMPREHENSIVE PROJECT: E-Commerce System
         *
         * Instruksi: Implementasikan sistem e-commerce yang menerapkan
         * semua konsep abstraction dan polymorphism.
         */

        // ===== SETUP SYSTEM =====
        System.out.println("=== E-COMMERCE SYSTEM ===");
        System.out.println("TechMart E-Commerce System Initialized\n");

        // Latihan 1: Buat produk (Polymorphism: Product reference, specific object)
        Electronics laptop = new Electronics("E001", "Laptop ASUS ROG", 15000000, 10, "2 years", 65);
        Book book = new Book("B001", "Clean Code", 250000, 50, "Robert C. Martin", 464, "978-0132350884");
        Clothing kaos = new Clothing("C001", "Kaos Polos Premium", 75000, 100, "L", "Cotton", "Black");

        // ===== DISPLAY PRODUCTS =====
        System.out.println("=== PRODUCT CATALOG ===");
        System.out.println("All Products Available:\n");
        // Abstraction & Polymorphism: Memanggil displayDetails() dari Product reference
        laptop.displayDetails();
        book.displayDetails();
        kaos.displayDetails();

        // ===== CUSTOMER REGISTRATION =====
        System.out.println("\n=== CUSTOMER REGISTRATION ===");
        // Polymorphism: Customer reference, specific object
        Customer budi = new RegularCustomer("C001", "Budi", "budi@email.com");
        Customer ani = new PremiumCustomer("C002", "Ani", "ani@email.com");
        Customer charlie = new VIPCustomer("C003", "Charlie", "charlie@email.com");

        // Polymorphism: displayInfo() & getDiscountPercentage()
        budi.displayInfo();
        ani.displayInfo();
        charlie.displayInfo();

        // ===== SHOPPING CART =====
        System.out.println("\n=== SHOPPING CART ===");
        ShoppingCart cart = new ShoppingCart (ani); // Customer Ani (Premium, 10% disc)
        cart.addItem(laptop, 1);
        cart.addItem(book, 2);
        cart.addItem(kaos, 5);
        System.out.println();
        cart.displayCart();

        // ===== PAYMENT =====
        System.out.println("\n=== PAYMENT PROCESSING ===");
        // Polymorphism: Payment interface, specific object
        Payment payment = new CreditCardPayment("1234567890123456");
        double total = cart.calculateTotal(); // Total setelah diskon customer

        if (payment.processPayment(total)) {
            System.out.println("Payment successful!");
            System.out.println("Transaction ID: " + payment.getTransactionId());
        }

        // ===== SHIPPING =====
        System.out.println("\n=== SHIPPING ===");
        // Polymorphism: ShippingMethod abstract class, specific object
        ShippingMethod shipping = new ExpressShipping();
        shipping.displayInfo();
        double totalWeight = 2.5; // Contoh berat total dalam kg
        double shippingCost = shipping.calculateShippingCost(totalWeight);
        System.out.printf("Shipping Cost for %.1fkg: Rp %,.0f\n", totalWeight, shippingCost);

        // ===== ORDER SUMMARY =====
        System.out.println("\n=== ORDER SUMMARY ===");
        Order order = new Order("ORD-20250102-001", ani, cart, payment, shipping, totalWeight);
        order.displayOrderSummary();

        // Test stock update: Laptop stock should be 9, Book 48, Kaos 95.
        // System.out.println("\nStock after purchase:");
        // System.out.println("Laptop stock: " + laptop.stok);
    }
}
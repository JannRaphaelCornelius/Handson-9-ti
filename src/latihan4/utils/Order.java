package latihan4.utils;

import latihan4.customer.Customer;
import latihan4.payment.Payment;
import latihan4.shipping.ShippingMethod;

public class Order {
    private String orderId;
    private Customer customer;
    private ShoppingCart cart;
    private Payment payment;
    private ShippingMethod shipping;
    private double weightKg;
    private double finalTotal;

    public Order(String orderId, Customer customer, ShoppingCart cart, Payment payment, ShippingMethod shipping, double weightKg) {
        this.orderId = orderId;
        this.customer = customer;
        this.cart = cart;
        this.payment = payment;
        this.shipping = shipping;
        this.weightKg = weightKg;

        double cartTotal = cart.calculateTotal();
        double shippingCost = shipping.calculateShippingCost(weightKg);
        this.finalTotal = cartTotal + shippingCost;
    }

    public void displayOrderSummary() {
        System.out.println("======================================");
        System.out.println("       TECHMART ORDER INVOICE         ");
        System.out.println("======================================");
        System.out.println("Order ID: " + orderId);
        System.out.println("--- Customer Information ---");
        System.out.printf("ID: %s | Name: %s | Discount Level: %.0f%%\n",
                customer.getId(), customer.getName(), customer.getDiscountPercentage() * 100);

        System.out.println("\n--- Order Items ---");
        for (CartItem item : cart.getItems()) {
            System.out.printf("  - %d x %s @ Rp %,.0f = Rp %,.0f\n",
                    item.getQuantity(), item.getProduct().getName(), item.getProduct().getPrice(), item.calculateSubtotal());
        }

        System.out.println("\n--- Financial Summary ---");
        double subtotal = cart.calculateSubtotal();
        double discount = cart.calculateDiscount();
        double totalBeforeShipping = cart.calculateTotal();
        double shippingCost = shipping.calculateShippingCost(weightKg);

        System.out.printf("Subtotal (Gross):   Rp %,15.0f\n", subtotal);
        System.out.printf("Member Discount:   -Rp %,15.0f\n", discount);
        System.out.printf("Total (Net):        Rp %,15.0f\n", totalBeforeShipping);
        System.out.printf("Shipping (%s, %.1fkg): +Rp %,15.0f\n",
                shipping.getMethodName(), weightKg, shippingCost);
        System.out.println("--------------------------------------");
        System.out.printf("**FINAL TOTAL DUE:** **Rp %,15.0f**\n", finalTotal);

        System.out.println("\n--- Payment & Shipping Details ---");
        System.out.println("Payment Method: " + payment.getPaymentMethod());
        System.out.println("Transaction ID: " + payment.getTransactionId());
        System.out.println("Shipping Method: " + shipping.getMethodName());
        System.out.println("Estimated Delivery: " + shipping.getEstimatedDelivery());
        System.out.println("======================================");
    }
}
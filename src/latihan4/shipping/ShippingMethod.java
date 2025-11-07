package latihan4.shipping;

public abstract class ShippingMethod {
    protected String method;
    protected double ratePerKg;
    protected String estimatedDelivery;

    public ShippingMethod(String method, double ratePerKg, String estimatedDelivery) {
        this.method = method;
        this.ratePerKg = ratePerKg;
        this.estimatedDelivery = estimatedDelivery;
    }

    // Abstract methods
    public abstract double calculateShippingCost(double weight);
    public abstract String getEstimatedDelivery();

    // Concrete method
    public void displayInfo() {
        System.out.println("Shipping Method: " + method);
        System.out.printf("Rate: Rp %,.0f/kg\n", ratePerKg);
        System.out.println("Estimated Delivery: " + estimatedDelivery);
    }

    public String getMethodName() {
        return method;
    }
}
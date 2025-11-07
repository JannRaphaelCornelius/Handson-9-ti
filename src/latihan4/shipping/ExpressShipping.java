package latihan4.shipping;

public class ExpressShipping extends ShippingMethod {
    private static final double RATE = 20000;
    private static final String DELIVERY = "1-2 business days";

    public ExpressShipping() {
        super("Express Shipping", RATE, DELIVERY);
    }

    @Override
    public double calculateShippingCost(double weight) {
        return weight * RATE;
    }

    @Override
    public String getEstimatedDelivery() {
        return DELIVERY;
    }
}
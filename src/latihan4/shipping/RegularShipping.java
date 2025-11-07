package latihan4.shipping;

public class RegularShipping extends ShippingMethod {
    private static final double RATE = 10000;
    private static final String DELIVERY = "3-5 business days";

    public RegularShipping() {
        super("Regular Shipping", RATE, DELIVERY);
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
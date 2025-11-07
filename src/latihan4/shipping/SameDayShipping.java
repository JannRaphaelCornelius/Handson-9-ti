package latihan4.shipping;

public class SameDayShipping extends ShippingMethod {
    private static final double RATE = 35000;
    private static final String DELIVERY = "Same day (if ordered before 12:00)";

    public SameDayShipping() {
        super("Same Day Shipping", RATE, DELIVERY);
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
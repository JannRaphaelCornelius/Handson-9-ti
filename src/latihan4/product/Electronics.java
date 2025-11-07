package latihan4.product;

public class Electronics extends Product {
    private String warranty;
    private int powerConsumption;

    public Electronics(String id, String nama, double harga, int stok, String warranty, int powerConsumption) {
        super(id, nama, harga, stok);
        this.warranty = warranty;
        this.powerConsumption = powerConsumption;
    }

    @Override
    public void displayDetails() {
        System.out.println("------------------------------------");
        System.out.println("Product Type: Electronics");
        System.out.println("ID: " + id + ", Name: " + nama);
        System.out.println("Price: Rp " + String.format("%,.0f", harga));
        System.out.println("Stock: " + stok + (isAvailable() ? "" : " (Out of Stock)"));
        System.out.println("Warranty: " + warranty + ", Power: " + powerConsumption + "W");
        System.out.println("------------------------------------");
    }
}
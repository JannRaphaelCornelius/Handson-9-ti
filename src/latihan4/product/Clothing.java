package latihan4.product;

public class Clothing extends Product {
    private String size;
    private String material;
    private String color;

    public Clothing(String id, String nama, double harga, int stok, String size, String material, String color) {
        super(id, nama, harga, stok);
        this.size = size;
        this.material = material;
        this.color = color;
    }

    @Override
    public void displayDetails() {
        System.out.println("------------------------------------");
        System.out.println("Product Type: Clothing");
        System.out.println("ID: " + id + ", Name: " + nama);
        System.out.println("Price: Rp " + String.format("%,.0f", harga));
        System.out.println("Stock: " + stok + (isAvailable() ? "" : " (Out of Stock)"));
        System.out.println("Size: " + size + ", Material: " + material + ", Color: " + color);
        System.out.println("------------------------------------");
    }
}
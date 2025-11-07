package latihan4.product;

public class Book extends Product {
    private String author;
    private int pages;
    private String isbn;

    public Book(String id, String nama, double harga, int stok, String author, int pages, String isbn) {
        super(id, nama, harga, stok);
        this.author = author;
        this.pages = pages;
        this.isbn = isbn;
    }

    @Override
    public void displayDetails() {
        System.out.println("------------------------------------");
        System.out.println("Product Type: Book");
        System.out.println("ID: " + id + ", Name: " + nama);
        System.out.println("Price: Rp " + String.format("%,.0f", harga));
        System.out.println("Stock: " + stok + (isAvailable() ? "" : " (Out of Stock)"));
        System.out.println("Author: " + author + ", Pages: " + pages + ", ISBN: " + isbn);
        System.out.println("------------------------------------");
    }
}
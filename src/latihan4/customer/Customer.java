package latihan4.customer;

public abstract class Customer {
    protected String id;
    protected String nama;
    protected String email;

    public Customer(String id, String nama, String email) {
        this.id = id;
        this.nama = nama;
        this.email = email;
    }

    public abstract double getDiscountPercentage();

    public void displayInfo() {
        System.out.printf("Customer ID: %s, Name: %s, Email: %s, Discount Level: %.0f%%\n",
                id, nama, email, getDiscountPercentage() * 100);
    }

    public String getName() {
        return nama;
    }

    public String getId() {
        return id;
    }
}
package latihan4.utils;

import latihan4.product.Product;
import latihan4.customer.Customer;
import java.util.Map;
import java.util.HashMap;

public class Store {
    private Map<String, Product> productCatalog;
    private Map<String, Customer> customerRegistry;

    public Store() {
        this.productCatalog = new HashMap<>();
        this.customerRegistry = new HashMap<>();
    }

    public void addProduct(Product product) {
        if (!productCatalog.containsKey(product.getId())) {
            productCatalog.put(product.getId(), product);
            System.out.println("Store: Product " + product.getName() + " added to catalog.");
        }
    }

    public Product getProductById(String id) {
        return productCatalog.get(id);
    }

    public void displayAllProducts() {
        for (Product p : productCatalog.values()) {
            p.displayDetails();
        }
    }

    public void registerCustomer(Customer customer) {
        if (!customerRegistry.containsKey(customer.getId())) {
            customerRegistry.put(customer.getId(), customer);
            System.out.println("Store: Customer " + customer.getName() + " registered successfully.");
        }
    }

    public Customer getCustomerById(String id) {
        return customerRegistry.get(id);
    }

    public void displayAllCustomers() {
        for (Customer c : customerRegistry.values()) {
            c.displayInfo();
        }
    }
}
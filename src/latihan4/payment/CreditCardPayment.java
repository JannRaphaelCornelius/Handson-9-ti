package latihan4.payment;

import java.util.UUID;

public class CreditCardPayment implements Payment {
    private String cardNumber;
    private String transactionId;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean processPayment(double amount) {
        // Simulasi proses pembayaran
        if (amount > 0) {
            this.transactionId = "CC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            System.out.printf("Processing Credit Card payment for Rp %,.0f...\n", amount);
            // Anggap selalu berhasil dalam simulasi
            return true;
        }
        return false;
    }

    @Override
    public String getPaymentMethod() {
        return "Credit Card (ending " + cardNumber.substring(cardNumber.length() - 4) + ")";
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}
package latihan4.payment;

import java.util.UUID;

public class BankTransferPayment implements Payment {
    private String bankDetails;
    private String transactionId;

    public BankTransferPayment(String bankDetails) {
        this.bankDetails = bankDetails;
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount > 0) {
            this.transactionId = "BT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            System.out.printf("Processing Bank Transfer payment for Rp %,.0f...\n", amount);
            // Pembayaran via transfer biasanya 'pending' sampai dikonfirmasi
            System.out.println("Note: Payment must be completed via bank transfer to " + bankDetails);
            return true; // Anggap proses inisiasi berhasil
        }
        return false;
    }

    @Override
    public String getPaymentMethod() {
        return "Bank Transfer";
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}
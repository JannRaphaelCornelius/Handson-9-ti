package latihan4.payment;

import java.util.UUID;

public class EWalletPayment implements Payment {
    private String walletNumber;
    private String transactionId;

    public EWalletPayment(String walletNumber) {
        this.walletNumber = walletNumber;
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount > 0) {
            this.transactionId = "EW-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            System.out.printf("Processing E-Wallet payment for Rp %,.0f...\n", amount);
            return true;
        }
        return false;
    }

    @Override
    public String getPaymentMethod() {
        return "E-Wallet";
    }

    @Override
    public String getTransactionId() {
        return transactionId;
    }
}
package Adapter;

import java.util.Random;

public class GooglePayService {
    private String walletId;
    private Random random;

    public GooglePayService(String walletId) {
        this.walletId = walletId;
        this.random = new Random();
    }

    public void executePayment(double price) {
        String paymentId = "GP_" + random.nextInt(1000000);
        System.out.println("\n[Google Pay] Processing payment...");
        System.out.println("  Wallet: " + maskWallet(walletId));
        System.out.println("  Amount: $" + price);
        System.out.println("  Payment ID: " + paymentId);
        System.out.println("  Status: SUCCESS");
    }

    public void cancelPayment(String paymentId) {
        System.out.println("[Google Pay] Cancelling payment: " + paymentId);
    }

    private String maskWallet(String wallet) {
        if (wallet.length() <= 6) return "****";
        return wallet.substring(0, 3) + "****" + wallet.substring(wallet.length() - 3);
    }
}
package Adapter;

import java.util.Random;

public class StripePaymentService {
    private String apiKey;
    private Random random;

    public StripePaymentService(String apiKey) {
        this.apiKey = apiKey;
        this.random = new Random();
    }

    public void makeTransaction(double totalAmount) {
        String chargeId = "ch_" + random.nextInt(1000000);
        System.out.println("\n[Stripe] Processing transaction...");
        System.out.println("  API Key: " + maskApiKey(apiKey));
        System.out.println("  Amount: $" + totalAmount);
        System.out.println("  Charge ID: " + chargeId);
        System.out.println("  Status: succeeded");
    }

    public void refundTransaction(String chargeId) {
        System.out.println("[Stripe] Refunding transaction: " + chargeId);
    }

    private String maskApiKey(String key) {
        if (key.length() <= 8) return "****";
        return key.substring(0, 4) + "****" + key.substring(key.length() - 4);
    }
}
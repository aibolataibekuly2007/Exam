package Adapter;

import java.util.Random;

public class PayPalPaymentProcessor implements IPaymentProcessor {
    private String email;
    private Random random;

    public PayPalPaymentProcessor(String email) {
        this.email = email;
        this.random = new Random();
    }

    @Override
    public void processPayment(double amount) {
        String transactionId = "PP" + random.nextInt(1000000);
        System.out.println("\n[PayPal] Processing payment...");
        System.out.println("  Account: " + email);
        System.out.println("  Amount: $" + amount);
        System.out.println("  Transaction ID: " + transactionId);
        System.out.println("  Status: COMPLETED");
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal (" + email + ")";
    }
}
package Adapter;

public class StripePaymentAdapter implements IPaymentProcessor {
    private StripePaymentService stripeService;
    private String lastChargeId;

    public StripePaymentAdapter(String apiKey) {
        this.stripeService = new StripePaymentService(apiKey);
    }

    @Override
    public void processPayment(double amount) {
        stripeService.makeTransaction(amount);
    }

    @Override
    public String getPaymentMethod() {
        return "Stripe (Credit Card)";
    }
}
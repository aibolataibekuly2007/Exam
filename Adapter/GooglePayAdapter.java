package Adapter;

public class GooglePayAdapter implements IPaymentProcessor {
    private GooglePayService googlePayService;

    public GooglePayAdapter(String walletId) {
        this.googlePayService = new GooglePayService(walletId);
    }

    @Override
    public void processPayment(double amount) {
        googlePayService.executePayment(amount);
    }

    @Override
    public String getPaymentMethod() {
        return "Google Pay";
    }
}
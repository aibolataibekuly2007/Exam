package Adapter;

public class ApplePayAdapter implements IPaymentProcessor {
    private ApplePayService applePayService;

    public ApplePayAdapter(String deviceId) {
        this.applePayService = new ApplePayService(deviceId);
    }

    @Override
    public void processPayment(double amount) {
        applePayService.authorizePayment(amount);
    }

    @Override
    public String getPaymentMethod() {
        return "Apple Pay";
    }
}
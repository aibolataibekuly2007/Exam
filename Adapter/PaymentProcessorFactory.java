package Adapter;

public class PaymentProcessorFactory {

    public static IPaymentProcessor createPayPalProcessor(String email) {
        return new PayPalPaymentProcessor(email);
    }

    public static IPaymentProcessor createStripeProcessor(String apiKey) {
        return new StripePaymentAdapter(apiKey);
    }

    public static IPaymentProcessor createGooglePayProcessor(String walletId) {
        return new GooglePayAdapter(walletId);
    }

    public static IPaymentProcessor createApplePayProcessor(String deviceId) {
        return new ApplePayAdapter(deviceId);
    }
}
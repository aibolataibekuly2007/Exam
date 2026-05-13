package Adapter;

import java.util.Random;

public class ApplePayService {
    private String deviceId;
    private Random random;

    public ApplePayService(String deviceId) {
        this.deviceId = deviceId;
        this.random = new Random();
    }

    public void authorizePayment(double amount) {
        String authCode = "AP_" + random.nextInt(1000000);
        System.out.println("\n[Apple Pay] Authorizing payment...");
        System.out.println("  Device: " + maskDevice(deviceId));
        System.out.println("  Amount: $" + amount);
        System.out.println("  Authorization Code: " + authCode);
        System.out.println("  Status: Approved");
    }

    public void capturePayment(String authCode) {
        System.out.println("[Apple Pay] Capturing payment: " + authCode);
    }

    private String maskDevice(String device) {
        if (device.length() <= 6) return "****";
        return device.substring(0, 4) + "****";
    }
}
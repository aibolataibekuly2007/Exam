package Adapter;

import java.util.Scanner;

public class PaymentMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Payment System (Adapter Pattern) ===\n");

        while (true) {
            System.out.println("\nSelect payment method:");
            System.out.println("1. PayPal (Existing System)");
            System.out.println("2. Stripe (External - via Adapter)");
            System.out.println("3. Google Pay (External - via Adapter)");
            System.out.println("4. Apple Pay (External - via Adapter)");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) break;

            IPaymentProcessor processor = null;

            switch (choice) {
                case 1:
                    System.out.print("Enter PayPal email: ");
                    String email = scanner.nextLine();
                    processor = PaymentProcessorFactory.createPayPalProcessor(email);
                    break;
                case 2:
                    System.out.print("Enter Stripe API Key: ");
                    String apiKey = scanner.nextLine();
                    processor = PaymentProcessorFactory.createStripeProcessor(apiKey);
                    break;
                case 3:
                    System.out.print("Enter Google Pay Wallet ID: ");
                    String walletId = scanner.nextLine();
                    processor = PaymentProcessorFactory.createGooglePayProcessor(walletId);
                    break;
                case 4:
                    System.out.print("Enter Apple Pay Device ID: ");
                    String deviceId = scanner.nextLine();
                    processor = PaymentProcessorFactory.createApplePayProcessor(deviceId);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    continue;
            }

            System.out.print("\nEnter amount to pay: $");
            double amount = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("\n" + "=".repeat(60));
            System.out.println("PAYMENT DETAILS:");
            System.out.println("Method: " + processor.getPaymentMethod());
            processor.processPayment(amount);
            System.out.println("=".repeat(60));
        }

        scanner.close();
        System.out.println("\nThank you for your payment!");
    }
}
package org.example.payment;

import org.example.model.PaymentResult;

public class PaypalPayment extends PaymentMethod {
    private final String email;
    private final double balance;

    public PaypalPayment(String email,  double balance) {
        super("PayPal");
        this.email = email;
        this.balance = balance;
    }

    @Override
    public PaymentResult processPayment(double amount) {
        if (email == null || email.isBlank()) {
            return new  PaymentResult(false, "Enter a valid email");
        }
        if (!email.contains("@")) {
            return new  PaymentResult(false, "Enter a valid email");
        }
        if (balance < amount || !Double.isFinite(amount) || amount <= 0) {
            return new PaymentResult(false, "Insufficient funds");
        }
        amount = (double) Math.round(amount * 100) / 100;
        return new PaymentResult(true, "Paid " + amount + " using PayPal");
    }
}

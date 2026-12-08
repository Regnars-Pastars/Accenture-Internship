package org.example.payment;

import org.example.model.PaymentResult;

public class ApplePayPayment extends PaymentMethod {
    private final String email;
    private final String cardNumber;
    private final double balance;

    public ApplePayPayment(String email,  String cardNumber,  double balance) {
        super("ApplePay");
        this.email = email;
        this.cardNumber = cardNumber;
        this.balance = balance;
    }

    @Override
    public PaymentResult processPayment(double amount){
        if (email == null || email.isBlank()) {
            return new PaymentResult(false, "Enter a valid email");
        }
        if (cardNumber == null || cardNumber.isBlank() || cardNumber.length() < 16) {
            return new PaymentResult(false, "Enter a valid card number");
        }
        if (!email.contains("@")) {
            return new PaymentResult(false, "Enter a valid email");
        }
        if (balance < amount || !Double.isFinite(amount) || amount <= 0) {
            return new PaymentResult(false, "Insufficient funds");
    }
        amount = (double) Math.round(amount * 100) / 100;
        return new PaymentResult(true, "Paid " + amount + " using ApplePay");
    }
}
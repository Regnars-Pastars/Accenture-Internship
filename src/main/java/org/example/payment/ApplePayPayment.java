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
    public PaymentResult processPayment(double amount) {
        return new PaymentResult(true, "Paid " + amount + " using ApplePay");
    }
}
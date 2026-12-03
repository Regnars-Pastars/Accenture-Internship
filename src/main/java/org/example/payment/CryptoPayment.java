package org.example.payment;

import org.example.model.PaymentResult;

public class CryptoPayment extends PaymentMethod {
    private final String wallet;
    private final String password;
    private final double balance;

    public CryptoPayment(String wallet, String password, double balance) {
        super("Crypto");
        this.wallet = wallet;
        this.password = password;
        this.balance = balance;
    }

    @Override
    public PaymentResult processPayment(double amount) {
        return new PaymentResult(true, "Paid " + amount + " using Crypto wallet");
    }
}
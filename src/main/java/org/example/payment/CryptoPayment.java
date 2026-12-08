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
        if (wallet == null || wallet.isBlank()){
            return new PaymentResult(false, "Crypto wallet is needed");
        }
        if (password == null || password.isBlank()){
            return new PaymentResult(false, "Enter a password");
        }
        if (balance < amount || !Double.isFinite(amount) || amount <= 0) {
            return new PaymentResult(false, "Insufficient funds");
        }
        amount = (double) Math.round(amount * 100) / 100;
        return new PaymentResult(true, "Paid " + amount + " using Crypto wallet");
    }
}
package org.example.payment;

import org.example.model.PaymentResult;

public class GiftCardPayment extends PaymentMethod{
    private final String code;
    private final double balance;

    public GiftCardPayment(String code, double balance) {
        super("GiftCard");
        this.code = code;
        this.balance = balance;
    }

    @Override
    public PaymentResult processPayment(double amount){
        if (code == null || code.isBlank()){
            return new PaymentResult(false, "Enter a code");
        }
        if (balance < amount || !Double.isFinite(amount) || amount <= 0){
            return new  PaymentResult(false, "Insufficient funds");
        }
        amount = (double) Math.round(amount * 100) / 100;
        return new PaymentResult(true, "Paid " + amount + " using gift card");
    }
    public String getCode() {
        return code;
    }
}

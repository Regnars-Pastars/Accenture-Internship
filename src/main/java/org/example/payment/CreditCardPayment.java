package org.example.payment;

import org.example.model.PaymentResult;

public class CreditCardPayment extends PaymentMethod {
    private final String cardNumber;
    private final String cardHolderName;
    private final double balance;

    public CreditCardPayment(String cardNumber, String cardHolderName,  double balance) {
        super("CreditCard");
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.balance = balance;

    }

    @Override
    public PaymentResult processPayment(double amount) {
        if (cardNumber == null || cardNumber.isBlank()) {
            return new PaymentResult(false, "Enter a valid card number");
        }
        if (cardHolderName == null || cardHolderName.isBlank()) {
            return new PaymentResult(false, "Enter a valid card holder name");
        }
        if (cardNumber.length() < 16) {
            return new PaymentResult(false, "Enter a valid card number");
        }
        if (balance < amount || !Double.isFinite(amount)){
            return new PaymentResult(false, "Insufficient funds");
        }
        amount = (double) Math.round(amount * 100) / 100;
        return new PaymentResult(true, "Paid " + amount + "$ using credit card ending with " + cardNumber.substring(cardNumber.length() - 4));
    }
}

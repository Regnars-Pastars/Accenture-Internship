package org.example.payment;

public class InternalTransactionFees extends Fees {
    private final double feePercent = 1.2;

    @Override
    public double calculateFee(double amount) {
        return amount * feePercent / 100;
    }
}

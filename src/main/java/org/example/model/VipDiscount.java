package org.example.model;

public class VipDiscount extends Discount {
    private final double percentage = 20;
    public VipDiscount() {
        super("VIP");
    }

    @Override
    public double apply(double originalAmount) {
        return originalAmount - (originalAmount * percentage / 100);
    }
}

package org.example.payment;

import org.example.model.Order;
import org.example.model.PaymentResult;

public class PaymentProcessor {
    private final Fees fees = new InternalTransactionFees();
    public PaymentResult process(Order order, PaymentMethod paymentMethod){
        if (order.isPaid()) {
            System.out.println("Order has been paid");
            return new PaymentResult(false, "ERROR");
        }
        if (order.getItems().isEmpty()){
            System.out.println("Order has no items in it");
            return new PaymentResult(false, "ERROR");
        }

        double total = order.calculateTotal();
        double fee = fees.calculateFee(total);
        double finalAmount = total + fee;
        PaymentResult result = paymentMethod.pay(finalAmount);

        if(result.isSuccessful()){
            order.markAsPaid();
        }

        return result;
    }
}

package org.example.payment;

public class PaymentMethodFactory {
    public static PaymentMethod createCreditCardPayment(String cardNumber,String cardHolderName, double balance){
        return new CreditCardPayment(cardNumber,cardHolderName,balance);
    }

    public static PaymentMethod createApplePayPayment(String email, String cardNumber, double balance){
        return new ApplePayPayment(email, cardNumber, balance);
    }

    public static PaymentMethod createCryptoPayment(String wallet, String password, double balance){
        return new CryptoPayment(wallet, password, balance);
    }

    public static PaymentMethod createGiftCardPayment(String code, double balance){
        return new GiftCardPayment(code, balance);
    }

    public static PaymentMethod createPaypalPayment(String email, double balance){
        return new PaypalPayment(email, balance);
    }
}

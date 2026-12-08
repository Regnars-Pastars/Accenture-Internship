package org.example.menu;

import org.example.config.AppConfig;
import org.example.model.Order;
import org.example.model.OrderItem;
import org.example.model.PaymentResult;
import org.example.payment.PaymentMethod;
import org.example.payment.PaymentMethodFactory;
import org.example.payment.PaymentProcessor;
import org.example.model.FixedAmountDiscount;
import org.example.model.PercentageDiscount;
import org.example.model.NoDiscount;
import org.example.model.VipDiscount;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final PaymentProcessor paymentProcessor = new PaymentProcessor();

    private Order currentOrder;
    private final List<Order> orderHistory = new ArrayList<>();

    public void start(){
        AppConfig config = AppConfig.getInstance();
        System.out.println("Welcome to " + config.getApplicationName());

        boolean running = true;
        while(running){
            printMenu();

            int option = Integer.parseInt(scanner.nextLine());

            switch (option){
                case 1 -> createOrder();
                case 2 -> addItem();
                case 3 -> viewOrder();
                case 4 -> payOrder();
                case 5 -> selectDiscount();
                case 6 -> viewOrderHistory();
                case 0 -> running = false;
                default -> System.out.println("Invalid option");
            }
        }
        System.out.println("Bye!");
    }

    private double readDouble(String message){
        while (true){
            try {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine().replaceAll(",", "."));
            } catch (NumberFormatException e){
                System.out.println("Enter a valid number!");
            }
        }
    }

    private void createOrder(){
        System.out.println("Customer name:");
        String customerName = scanner.nextLine();
        if  (customerName.isBlank()){
            System.out.println("Customer name cannot be empty!");
            return;
        }

        currentOrder = Order.builder()
                .customerName(customerName)
                .build();
        System.out.println("Order created for " + customerName);
    }

    private void addItem(){
        if (currentOrder == null){
            System.out.println("Create an order first!");
            return;
        }

        System.out.println("Item name:");
        String itemName = scanner.nextLine();
        if (!itemName.matches("[a-zA-Z]+")){
            System.out.println("Enter a valid item!");
            return;
        }

        System.out.println("Price:");
        double price;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e){
            System.out.println("Enter a valid price!😊");
            return;
        }

        System.out.println("Quantity:");
        int quantity;
        try {
            quantity = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e){
            System.out.println("Enter a valid quantity!😊");
            return;
        }

        currentOrder.addItem(new OrderItem(itemName, price, quantity));
        System.out.println("Item added to order");

    }

    private void viewOrder(){
        if (currentOrder == null){
            System.out.println("There is no order!");
            return;
        }

        System.out.println("Customer: " + currentOrder.getCustomerName());
        System.out.println("Status: " + currentOrder.getStatus());
        System.out.println("Items:");

        for (OrderItem item : currentOrder.getItems()){
            System.out.println("- " + item);
        }

        System.out.println("Discount: " + currentOrder.getDiscountCode());
        System.out.println("Total + Tax(21%): " + currentOrder.calculateTotal() + " " + AppConfig.getInstance().getCurrency());
    }

    private void viewOrderHistory() {
        if (orderHistory.isEmpty()){
            System.out.println("There is no saved order to show");
            return;
        }

        double totalSum = 0;

        System.out.println("======Completed orders======");

        for (Order order : orderHistory) {
            System.out.println("Customer: " + order.getCustomerName());
            System.out.println("Items:");

            for (OrderItem item : order.getItems()){
                System.out.println("- " + item);
            }

            System.out.println("Total + Tax(21%): " + order.calculateTotal() + " " + AppConfig.getInstance().getCurrency());
            System.out.println("-----------------------------");

            totalSum += order.calculateTotal();
        }
        System.out.println("Total spent: " + totalSum);
    }

    private void payOrder(){
        if (currentOrder == null){
            System.out.println("There is no order to pay for!");
            return;
        }

        System.out.println("""
                Select payment method:
                1. Credit Card
                2. PayPal
                3. Gift Card
                4. ApplePay
                5. Crypto
                """);
        int option = Integer.parseInt(scanner.nextLine());

        PaymentMethod paymentMethod = switch(option){
            case 1 -> createCreditCardPayment();
            case 2 -> createPaypalPayment();
            case 3 -> createGiftCardPayment();
            case 4 -> createApplePayPayment();
            case 5 -> createCryptoPayment();
            default -> throw new IllegalArgumentException("Invalid payment method");
        };

        PaymentResult result = paymentProcessor.process(currentOrder, paymentMethod);
        System.out.println(result.getMessage());
        if (result.isSuccessful()){
            orderHistory.add(currentOrder);
            System.out.println("Order has been saved to 'Order History'");
        }
    }

    private void selectDiscount(){
        if (currentOrder == null || currentOrder.isPaid()){
            System.out.println("Cannot apply discount to orders who are paid or empty");
            return;
        }
        System.out.println("""
                Select discount:
                1. No discount
                2. Percentage discount
                3. Fixed amount discount
                4. VIP customer discount
                """);

        int option = Integer.parseInt(scanner.nextLine());

        switch(option){
            case 1:
                currentOrder.applyDiscount(new NoDiscount());
                break;
            case 2:
                double percentage = readDouble("Enter discount percentage: ");
                if (percentage <= 0){
                    System.out.println("Enter a valid discount percentage!");
                    break;
                }
                currentOrder.applyDiscount(new PercentageDiscount("percentage", percentage));
                System.out.println("Discount applied successfully! Thank you!");
                break;
            case 3:
                double amount = readDouble("Enter discount amount: ");
                if (amount <= 0) {
                    System.out.println("Enter  a valid discount amount!");
                    break;
                }
                currentOrder.applyDiscount(new FixedAmountDiscount("fixed", amount));
                System.out.println("Discount applied successfully! Thank you!");
                break;
            case 4:
                currentOrder.applyDiscount(new VipDiscount());
                System.out.println("VIP discount applied successfully! Thank you!");
                break;
            default:
                System.out.println("Invalid discount option");
                break;
        }
    }

    private PaymentMethod createCreditCardPayment(){
        System.out.println("Card number(length = 16):");
        String cardNumber = scanner.nextLine();

        System.out.println("Card holder name:");
        String cardHolderName = scanner.nextLine();

        System.out.println("Balance:");
        double balance = Double.parseDouble(scanner.nextLine());

        return PaymentMethodFactory.createCreditCardPayment(cardNumber,cardHolderName,balance);
    }

    private  PaymentMethod createPaypalPayment(){
        System.out.println("PayPal E-mail: ");
        String email = scanner.nextLine();

        System.out.println("Balance:");
        double balance = Double.parseDouble(scanner.nextLine());

        return PaymentMethodFactory.createPaypalPayment(email, balance);
    }

    private PaymentMethod createGiftCardPayment(){
        System.out.println("Code:");
        String code = scanner.nextLine();

        System.out.println("Balance:");
        double balance = Double.parseDouble(scanner.nextLine());

        return PaymentMethodFactory.createGiftCardPayment(code, balance);
    }

    private PaymentMethod createApplePayPayment(){
        System.out.println("Email:");
        String email = scanner.nextLine();

        System.out.println("Card number(lenght = 16):");
        String cardNumber = scanner.nextLine();

        System.out.println("Balance:");
        double balance = Double.parseDouble(scanner.nextLine());

        return PaymentMethodFactory.createApplePayPayment(email, cardNumber, balance);
    }

    private PaymentMethod createCryptoPayment(){
        System.out.println("Wallet address:");
        String wallet = scanner.nextLine();

        System.out.println("Password:");
        String password = scanner.nextLine();

        System.out.println("Balance:");
        double balance = Double.parseDouble(scanner.nextLine());

        return PaymentMethodFactory.createCryptoPayment(wallet, password,  balance);
    }
    private void printMenu(){
        System.out.println("""
                1. Create order
                2. Add item to order
                3. View order
                4. Pay order
                5. Add discount
                6. Order History
                0. Exit
                """);
    }
}

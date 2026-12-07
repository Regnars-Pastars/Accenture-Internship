package org.example.model;

import org.example.config.AppConfig;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String customerName;
    private final List<OrderItem> items;
    private OrderStatus status;
    private Discount discount = new NoDiscount();

    public String getDiscountCode() {
        return discount.getCode();
    }

    public Order(Builder builder) {
        this.customerName = builder.customerName;
        this.items = builder.items;
        this.status = OrderStatus.NEW;
    }

    public void addItem(OrderItem item){
        if (status == OrderStatus.PAID){
            System.out.println("Order has been paid");
            return;
        }
        items.add(item);
    }

    public double calculateTotal(){
        double price = items.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
        double discountedPrice = discount.apply(price);
        double tax = discountedPrice * AppConfig.getInstance().getTaxRate();
        return discountedPrice + tax;
    }

    public void markAsPaid(){
        if (items.isEmpty()){
            System.out.println("There are no items in this order");
            return;
        }
        this.status = OrderStatus.PAID;
    }

    public void applyDiscount(Discount discount){
        this.discount = discount;
    }

    public boolean isPaid(){
        return this.status == OrderStatus.PAID;
    }

    public List<OrderItem> getItems() {
        return items;
    }
    public String getCustomerName() {
        return customerName;
    }
    public OrderStatus getStatus() {
        return status;
    }
    public static Builder builder(){
        return new Builder();
    }
    public static class Builder{
        private String customerName;
        private List<OrderItem> items = new ArrayList<>();
        public Builder customerName(String customerName){
            this.customerName = customerName;
            return this;
        }
        public Builder addItem(OrderItem item){
            this.items.add(item);
            return this;
        }
        public Order build(){
            if (customerName == null || customerName.isBlank()){
                throw new IllegalArgumentException("Customer name cannot be empty");
            }
            return new Order(this);
        }
    }
}

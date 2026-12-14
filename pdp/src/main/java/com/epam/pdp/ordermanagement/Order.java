package com.epam.pdp.ordermanagement;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final int orderId;
    private final Customer customer;
    private final List<OrderItems> items = new ArrayList<>();

    public Order(int orderId,Customer customer)
    {
        this.orderId = orderId;
        this.customer = customer;
    }

    public void addItem(OrderItems item){
        if(item == null)
        {
            throw new IllegalArgumentException("Item can't be null");
        }
        items.add(item);
    }

    public double calculateTotal()
    {
        return items.stream()
                .mapToDouble(OrderItems::getSubTotal)
                .sum();
    }

    public void placeOrder() {

        if (items.isEmpty()) {
            throw new IllegalStateException("Order cannot be empty");
        }

        System.out.println("Order placed successfully!");
    }

    public void displayOrder() {

        System.out.println("Customer: " + customer.getName());
        System.out.println("Order ID: " + orderId);
        System.out.println("Total: " + calculateTotal());
    }

}

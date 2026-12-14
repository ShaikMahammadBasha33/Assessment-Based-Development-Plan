package com.epam.pdp.ordermanagement;

public class OrderMain {
    public static void main(String[] args) {
        Customer customer = new Customer(1, "Mahammad");

        Product laptop = new Product(101, "Laptop", 50000);
        Product mouse = new Product(102, "Mouse", 1000);

        Order order = new Order(1001, customer);

        order.addItem(new OrderItems(laptop, 1));
        order.addItem(new OrderItems(mouse, 2));

        order.displayOrder();

        order.placeOrder();
    }
}

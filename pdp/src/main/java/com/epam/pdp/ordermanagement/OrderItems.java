package com.epam.pdp.ordermanagement;

public class OrderItems {

    private final Product product;
    private final int quantity;

    public OrderItems(Product product,int quantity)
    {
        this.product = product;
        this.quantity = quantity;
    }

    public double getSubTotal()
    {
        return product.getPrice()*quantity;
    }
}

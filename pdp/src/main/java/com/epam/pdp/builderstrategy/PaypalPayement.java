package com.epam.pdp.builderstrategy;

public class PaypalPayement implements PaymentStrategy{

    public void pay(PaymentRequest paymentRequest)
    {
        System.out.println("Processing Paypal payment : "
        +paymentRequest.getCurrency()+" "+paymentRequest.getDescription());
    }
}

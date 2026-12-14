package com.epam.pdp.builderstrategy;

public class CreditcardPayment implements PaymentStrategy{

    public void pay(PaymentRequest paymentRequest)
    {
        System.out.println("processing credit card payment : "
        +paymentRequest.getCurrency()+paymentRequest.getDescription());
    }
}

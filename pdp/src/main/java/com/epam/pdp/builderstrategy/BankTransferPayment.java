package com.epam.pdp.builderstrategy;

public class BankTransferPayment implements PaymentStrategy{

    public void pay(PaymentRequest paymentRequest)
    {
        System.out.println("Processing the Bank transfer : "+paymentRequest.getCurrency()
        +" "+ paymentRequest.getDescription());
    }
}

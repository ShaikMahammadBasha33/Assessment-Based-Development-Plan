package com.epam.pdp.builderstrategy;

public class PaymentService {
    private final PaymentStrategy paymentStrategy;

    public PaymentService(PaymentStrategy paymentStrategy)
    {
        this.paymentStrategy=paymentStrategy;
    }

    public void processPayment(PaymentRequest request)
    {
        paymentStrategy.pay(request);
    }

}

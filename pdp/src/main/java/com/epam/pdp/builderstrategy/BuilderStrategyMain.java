package com.epam.pdp.builderstrategy;

public class BuilderStrategyMain {
    public static void main(String[] args) {
        PaymentRequest paymentRequest = PaymentRequest.builder(250.0)
                .currency("USD")
                .description("order payment")
                .build();

        PaymentService paymentService = new PaymentService(new CreditcardPayment());
        paymentService.processPayment(paymentRequest);

        PaymentService paymentService1 = new PaymentService(new PaypalPayement());
        paymentService1.processPayment(paymentRequest);

        PaymentService paymentService2 = new PaymentService(new BankTransferPayment());
        paymentService2.processPayment(paymentRequest);

    }
}


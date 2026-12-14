package com.epam.pdp.factory;

public class FactoryMain {
    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();
        notificationService.notifyUser("sms","message sent through sms");
        notificationService.notifyUser("whatsapp","message sent through whatsapp");

    }
}

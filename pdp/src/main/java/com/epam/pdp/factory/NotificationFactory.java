package com.epam.pdp.factory;

public class NotificationFactory {
    public static Notification createNotification(String type){
        if(type == null)
        {
             throw new IllegalArgumentException("Type not specified");
        }

        switch (type.toUpperCase())
        {
            case "EMAIL":
                return new EmailNotification();
            case "SMS":
                return new SMSNotification();
            case "WHATSAPP":
                return new WhatsappNotification();
            default:
                throw new IllegalArgumentException("unsupported notification type");
        }
    }
}

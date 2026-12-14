package com.epam.pdp.factory;

public class WhatsappNotification implements Notification{
    @Override
    public void send(String message)
    {
        System.out.println("Sending whatsapp notification : "+message);
    }
}

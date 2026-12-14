package com.epam.pdp.factory;

public class EmailNotification implements Notification{
    @Override
   public void send(String message){
        System.out.println("Sending EmailNotification : "+message);

    }
}

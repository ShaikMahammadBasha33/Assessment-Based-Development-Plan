package com.epam.pdp.factory;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NotificationServiceTest {

    @Test
    void shouldCreateEmailNotification() {
        Notification notification =
                NotificationFactory.createNotification("EMAIL");

        assertInstanceOf(EmailNotification.class, notification);
    }

    @Test
    void shouldCreateSmsNotification() {
        Notification notification =
                NotificationFactory.createNotification("SMS");

        assertInstanceOf(SMSNotification.class, notification);
    }

    @Test
    void shouldCreateWhatsappNotification() {
        Notification notification =
                NotificationFactory.createNotification("WHATSAPP");

        assertInstanceOf(WhatsappNotification.class, notification);
    }

    @Test
    void shouldRejectUnsupportedType() {
        assertThrows(
                IllegalArgumentException.class,
                () -> NotificationFactory.createNotification("PUSH")
        );
    }

    @Test
    void shouldRejectNullType() {
        assertThrows(
                IllegalArgumentException.class,
                () -> NotificationFactory.createNotification(null)
        );
    }
}

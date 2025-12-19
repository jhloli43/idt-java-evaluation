package com.pichincha.evaluation.service;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;
import com.pichincha.evaluation.model.Priority;
import com.pichincha.evaluation.model.Status;
import com.pichincha.evaluation.service.impl.NotificationServiceImpl;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {
    @InjectMocks
    private NotificationServiceImpl notificationService;

    @Test
    void testSaveNotification() {
        String email = "test@dummy.com";
        String message = "This is a test email message.";

        Notification notification = notificationService.save(email, message, Channel.EMAIL, Priority.HIGH);

        assertEquals(email, notification.getRecipient());
        assertEquals(message, notification.getMessage());
        assertEquals(Status.PENDING, notification.getStatus());
        assertEquals(new BigDecimal("0.10"), notification.getCost());
    }

    @Test
    void whenRecipientIsNull_shouldThrowException() {
        String message = "This is a test email message.";

        assertThrows(IllegalArgumentException.class, () -> {
            notificationService.save(null, message, Channel.EMAIL, Priority.HIGH);
        });
    }

    @Test
    void whenMessageIsTooLarge_shouldThrowException() {
        String email = "test@dummy.com";
        String message = "A".repeat(501);

        assertThrows(IllegalArgumentException.class, () -> {
            notificationService.save(email, message, Channel.EMAIL, Priority.HIGH);
        });
    }

    @Test
    void testSendNotification() {
        Notification notification = notificationService.save("test@dummy.com", "Message", Channel.EMAIL, Priority.HIGH);

        assertEquals(Status.PENDING, notification.getStatus());

        Notification sentNotification = notificationService.send(notification.getId());

        assertEquals(Status.SENT, sentNotification.getStatus());
        assertNotNull(sentNotification.getSentAt());
    }

    @Test
    void testCalculateTotalCost() {
        notificationService.save("test@dummy.com", "message", Channel.EMAIL, Priority.HIGH);
        notificationService.save("dummy@test.com", "message", Channel.EMAIL, Priority.HIGH);
        notificationService.save("1234567890", "message", Channel.SMS, Priority.MEDIUM);
        notificationService.save("device_001", "message", Channel.PUSH, Priority.LOW);

        BigDecimal totalCost = notificationService.calculateCost();

        assertEquals(new BigDecimal("0.75"), totalCost);
    }

    @Test
    void testFilterByStatus() {
        notificationService.save("test@dummy.com", "message", Channel.EMAIL, Priority.HIGH);
        notificationService.save("dummy@test.com", "message", Channel.EMAIL, Priority.HIGH);
        notificationService.save("1234567890", "message", Channel.SMS, Priority.MEDIUM);
        Notification notification = notificationService.save("device_001", "message", Channel.PUSH, Priority.LOW);

        notificationService.send(notification.getId());

        List<Notification> sentNotifications = notificationService.findByStatus(Status.SENT);
        List<Notification> pendingNotifications = notificationService.findByStatus(Status.PENDING);
        List<Notification> failedNotifications = notificationService.findByStatus(Status.FAILED);

        assertEquals(3, pendingNotifications.size());
        assertEquals(1, sentNotifications.size());
        assertEquals(0, failedNotifications.size());
    }
}

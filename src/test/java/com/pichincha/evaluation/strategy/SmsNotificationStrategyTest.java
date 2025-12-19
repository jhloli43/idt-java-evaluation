package com.pichincha.evaluation.strategy;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SmsNotificationStrategyTest {
    @Test
    void testStrategy() {
        SmsNotificationStrategy strategy = new SmsNotificationStrategy();

        assertEquals(new BigDecimal("0.50"), strategy.calculateCost());
        assertEquals(Channel.SMS, strategy.getChannel());

        assertThrows(IllegalArgumentException.class, () -> {
            strategy.sendNotification(Notification.builder().recipient("+519653214").build());
        });
    }
}

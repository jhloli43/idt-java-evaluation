package com.pichincha.evaluation.strategy;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PushNotificationStrategyTest {
    @Test
    void testStrategy() {
        PushNotificationStrategy strategy = new PushNotificationStrategy();

        assertEquals(new BigDecimal("0.05"), strategy.calculateCost());
        assertEquals(Channel.PUSH, strategy.getChannel());

        assertThrows(IllegalArgumentException.class, () -> {
            strategy.sendNotification(Notification.builder().recipient("device001").build());
        });
    }
}

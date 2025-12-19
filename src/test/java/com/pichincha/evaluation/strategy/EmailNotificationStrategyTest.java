package com.pichincha.evaluation.strategy;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmailNotificationStrategyTest {
    @Test
    void testStrategy() {
        EmailNotificationStrategy strategy = new EmailNotificationStrategy();

        assertEquals(new BigDecimal("0.10"), strategy.calculateCost());
        assertEquals(Channel.EMAIL, strategy.getChannel());

        assertThrows(IllegalArgumentException.class, () -> {
            strategy.sendNotification(Notification.builder().recipient("testdummy.com").build());
        });
    }
}

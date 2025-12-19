package com.pichincha.evaluation.factory;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;
import com.pichincha.evaluation.strategy.ChannelNotificationStrategy;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NotificationStrategyFactoryTest {
    @Test
    void testChannelNotificationStrategy() {
        NotificationStrategyFactory factory = new NotificationStrategyFactory();

        ChannelNotificationStrategy strategy = factory.getChannelNotificationStrategy(Channel.SMS);

        assertEquals(Channel.SMS, strategy.getChannel());
        assertEquals(new BigDecimal("0.50"), strategy.calculateCost());

        assertThrows(IllegalArgumentException.class, () -> {
            strategy.sendNotification(Notification.builder().recipient("testdummy.com").build());
        });
    }
}

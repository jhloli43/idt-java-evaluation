package com.pichincha.evaluation.strategy;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;

import java.math.BigDecimal;

public class PushNotificationStrategy implements ChannelNotificationStrategy {
    private static final BigDecimal COST = new BigDecimal("0.05");

    @Override
    public void sendNotification(Notification notification) {
        String recipient = notification.getRecipient();

        if (!recipient.startsWith("device_")) {
            throw new IllegalArgumentException("Invalid device token for push notification");
        }
    }

    @Override
    public BigDecimal calculateCost() {
        return COST;
    }

    @Override
    public Channel getChannel() {
        return Channel.PUSH;
    }
}

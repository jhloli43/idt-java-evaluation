package com.pichincha.evaluation.strategy;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;

import java.math.BigDecimal;

public class EmailNotificationStrategy implements ChannelNotificationStrategy {
    private static final BigDecimal COST = new BigDecimal("0.10");

    @Override
    public void sendNotification(Notification notification) {
        String recipient = notification.getRecipient();

        if (!recipient.contains("@")) {
            throw new IllegalArgumentException("Invalid email address: " + recipient);
        }
    }

    @Override
    public BigDecimal calculateCost() {
        return COST;
    }

    @Override
    public Channel getChannel() {
        return Channel.EMAIL;
    }
}

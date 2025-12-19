package com.pichincha.evaluation.strategy;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;

import java.math.BigDecimal;

public class SmsNotificationStrategy implements ChannelNotificationStrategy {
    private static final BigDecimal COST = new BigDecimal("0.50");

    @Override
    public void sendNotification(Notification notification) {
        String recipient = notification.getRecipient();

        if (recipient.length() != 10 || !recipient.matches("\\d+")) {
            throw new IllegalArgumentException("Invalid phone number format");
        }
    }

    @Override
    public BigDecimal calculateCost() {
        return COST;
    }

    @Override
    public Channel getChannel() {
        return Channel.SMS;
    }
}

package com.pichincha.evaluation.strategy;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;

import java.math.BigDecimal;

public interface ChannelNotificationStrategy {
    void sendNotification(Notification notification);
    BigDecimal calculateCost();
    Channel getChannel();
}

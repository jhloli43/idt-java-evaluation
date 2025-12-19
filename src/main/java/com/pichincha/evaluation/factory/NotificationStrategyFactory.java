package com.pichincha.evaluation.factory;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.strategy.ChannelNotificationStrategy;
import com.pichincha.evaluation.strategy.EmailNotificationStrategy;
import com.pichincha.evaluation.strategy.PushNotificationStrategy;
import com.pichincha.evaluation.strategy.SmsNotificationStrategy;

public class NotificationStrategyFactory {
    public ChannelNotificationStrategy getChannelNotificationStrategy(Channel channel) {
        return switch (channel) {
            case EMAIL -> new EmailNotificationStrategy();
            case SMS -> new SmsNotificationStrategy();
            case PUSH -> new PushNotificationStrategy();
        };
    }
}

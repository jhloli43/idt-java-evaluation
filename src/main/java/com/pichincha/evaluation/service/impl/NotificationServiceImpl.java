package com.pichincha.evaluation.service.impl;

import com.pichincha.evaluation.factory.NotificationStrategyFactory;
import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;
import com.pichincha.evaluation.model.Priority;
import com.pichincha.evaluation.model.Status;
import com.pichincha.evaluation.repository.NotificationRepository;
import com.pichincha.evaluation.service.NotificationService;
import com.pichincha.evaluation.strategy.ChannelNotificationStrategy;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository repository = new NotificationRepository();
    private final NotificationStrategyFactory notificationStrategyFactory = new NotificationStrategyFactory();

    private static final int MAX_LENGTH_MESSAGE = 500;

    @Override
    public Notification save(String recipient, String message, Channel channel, Priority priority) {
        checkRecipient(recipient);
        checkMessage(message);

        ChannelNotificationStrategy channelNotificationStrategy = notificationStrategyFactory.getChannelNotificationStrategy(channel);
        BigDecimal cost = channelNotificationStrategy.calculateCost();
        Notification notification = Notification.builder()
                .id(generateId())
                .recipient(recipient)
                .message(message)
                .channel(channel)
                .priority(priority)
                .status(Status.PENDING)
                .cost(cost)
                .createdAt(Timestamp.valueOf(LocalDateTime.now()))
                .build();

        repository.save(notification);

        return notification;
    }

    @Override
    public Notification send(String id) {
        Notification notification = repository.findById(id);
        if (notification == null) {
            throw new IllegalArgumentException("Notification with id " + id + " not found");
        }

        ChannelNotificationStrategy channelNotificationStrategy = notificationStrategyFactory.getChannelNotificationStrategy(notification.getChannel());

        try {
            channelNotificationStrategy.sendNotification(notification);

            notification.setStatus(Status.SENT);
            notification.setSentAt(Timestamp.valueOf(LocalDateTime.now()));
        } catch (Exception exception) {
            notification.setStatus(Status.FAILED);
        }

        repository.save(notification);

        return notification;
    }

    @Override
    public Notification findById(String id) {
        return repository.findById(id);
    }

    @Override
    public List<Notification> findByStatus(Status status) {
        return repository.findByStatus(status);
    }

    @Override
    public BigDecimal calculateCost() {
        BigDecimal totalCost = BigDecimal.ZERO;
        List<Notification> notifications = repository.findAll();

        for (Notification notification : notifications) {
            BigDecimal cost = notification.getCost();
            totalCost = totalCost.add(cost);
        }

        return totalCost;
    }

    private void checkRecipient(String recipient) {
        if (recipient == null || recipient.trim().isEmpty()) {
            throw new IllegalArgumentException("Recipient cannot be null or empty");
        }
    }

    private void checkMessage(String message) {
        if (message == null || message.trim().isEmpty() || message.length() > MAX_LENGTH_MESSAGE) {
            throw new IllegalArgumentException("Message cannot be null or empty or has more than " + MAX_LENGTH_MESSAGE + " characters");
        }
    }

    private String generateId() {
        return java.util.UUID.randomUUID().toString();
    }
}

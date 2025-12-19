package com.pichincha.evaluation.service;

import com.pichincha.evaluation.model.Channel;
import com.pichincha.evaluation.model.Notification;
import com.pichincha.evaluation.model.Priority;
import com.pichincha.evaluation.model.Status;

import java.math.BigDecimal;
import java.util.List;

public interface NotificationService {
    Notification save(String recipient, String message, Channel channel, Priority priority);
    Notification send(String id);
    Notification findById(String id);
    List<Notification> findByStatus(Status status);
    BigDecimal calculateCost();
}

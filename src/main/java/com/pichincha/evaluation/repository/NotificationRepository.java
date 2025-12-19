package com.pichincha.evaluation.repository;

import com.pichincha.evaluation.model.Notification;
import com.pichincha.evaluation.model.Status;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NotificationRepository {
    private final Map<String, Notification> notificationStorage = new HashMap<>();

    public void save(Notification notification) {
        notificationStorage.put(notification.getId(), notification);
    }

    public Notification findById(String id) {
        return notificationStorage.get(id);
    }

    public List<Notification> findAll() {
        return notificationStorage.values().stream().toList();
    }

    public List<Notification> findByStatus(Status status) {
        return notificationStorage
                .values()
                .stream()
                .filter(notification -> notification.getStatus().equals(status))
                .toList();
    }

    public int countAll() {
        return notificationStorage.size();
    }

    public void clearAll() {
        notificationStorage.clear();
    }
}

package com.pichincha.evaluation.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Timestamp;

@Getter
@Setter
@Builder
public class Notification {
    private String id;
    private String recipient;
    private String message;
    private Channel channel;
    private Priority priority;
    private Status status;
    private BigDecimal cost;
    private Timestamp createdAt;
    private Timestamp sentAt;
}

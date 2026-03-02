package com.ordercenter.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.UUID;

@Getter
@EqualsAndHashCode
@ToString
public class Order {

    private final UUID id;
    private final String name;
    private final String description;

    Order(CreateOrderRequest request) {
        this.id = UUID.randomUUID();
        this.name = request.getName();
        this.description = request.getDescription();
    }

    Order(UUID id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    Notification validate() {
        Notification notification = Notification.empty();
        StringValidator.notBlank("name", name, notification);
        return notification;
    }
}

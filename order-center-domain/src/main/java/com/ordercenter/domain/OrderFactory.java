package com.ordercenter.domain;

import java.util.UUID;

public class OrderFactory {

    public Creation<Order> create(CreateOrderRequest request) {
        Order order = new Order(request);
        Notification notification = order.validate();
        return Creation.of(order, notification);
    }

    public Order reconstruct(UUID id, String name, String description) {
        return new Order(id, name, description);
    }
}

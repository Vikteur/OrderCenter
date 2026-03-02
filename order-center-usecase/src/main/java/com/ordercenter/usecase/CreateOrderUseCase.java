package com.ordercenter.usecase;

import com.ordercenter.domain.CreateOrderRequest;
import com.ordercenter.domain.Creation;
import com.ordercenter.domain.Notification;
import com.ordercenter.domain.Order;
import com.ordercenter.domain.OrderFactory;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateOrderUseCase {

    private final OrderRepository orderRepository;
    private final OrderFactory orderFactory;

    public Creation<Order> execute(CreateOrderRequest request) {
        Creation<Order> creation = orderFactory.create(request);

        if (!creation.isValid()) {
            return creation;
        }

        orderRepository.save(creation.getValue());
        return creation;
    }
}

package com.ordercenter.usecase;

import com.ordercenter.domain.Order;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class GetAllOrdersUseCase {

    private final OrderRepository orderRepository;

    public List<Order> execute() {
        return orderRepository.getAll();
    }
}

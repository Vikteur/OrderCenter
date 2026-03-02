package com.ordercenter.usecase;

import com.ordercenter.domain.Order;

import java.util.List;

public interface OrderRepository {

    List<Order> getAll();

    void save(Order order);
}

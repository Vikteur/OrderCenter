package com.ordercenter.adapter.repository;

import com.ordercenter.adapter.gateway.OrderExternalGateway;
import com.ordercenter.adapter.mapper.OrderMapper;
import com.ordercenter.domain.Order;
import com.ordercenter.domain.OrderFactory;
import com.ordercenter.usecase.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DefaultOrderRepository implements OrderRepository {

    private final OrderExternalGateway orderExternalGateway;
    private final OrderFactory orderFactory;

    @Override
    public List<Order> getAll() {
        return orderExternalGateway.findAll().stream()
                .map(entity -> OrderMapper.toDomain(entity, orderFactory))
                .toList();
    }

    @Override
    public void save(Order order) {
        orderExternalGateway.save(OrderMapper.toJpaEntity(order));
    }
}

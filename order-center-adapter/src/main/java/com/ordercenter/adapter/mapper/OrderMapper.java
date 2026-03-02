package com.ordercenter.adapter.mapper;

import com.ordercenter.adapter.api.model.CreateOrderDTO;
import com.ordercenter.adapter.api.model.OrderDTO;
import com.ordercenter.adapter.gateway.OrderJpaEntity;
import com.ordercenter.domain.CreateOrderRequest;
import com.ordercenter.domain.Order;
import com.ordercenter.domain.OrderFactory;

public final class OrderMapper {

    private OrderMapper() {
    }

    public static CreateOrderRequest toCreateOrderRequest(CreateOrderDTO dto) {
        return CreateOrderRequest.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
    }

    public static OrderDTO toOrderDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setName(order.getName());
        dto.setDescription(order.getDescription());
        return dto;
    }

    public static OrderJpaEntity toJpaEntity(Order order) {
        return new OrderJpaEntity(
                order.getId(),
                order.getName(),
                order.getDescription()
        );
    }

    public static Order toDomain(OrderJpaEntity entity, OrderFactory orderFactory) {
        return orderFactory.reconstruct(
                entity.getId(),
                entity.getName(),
                entity.getDescription()
        );
    }
}

package com.ordercenter.adapter.gateway;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderExternalGateway extends JpaRepository<OrderJpaEntity, UUID> {
}

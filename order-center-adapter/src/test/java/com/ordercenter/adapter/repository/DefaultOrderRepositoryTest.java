package com.ordercenter.adapter.repository;

import com.ordercenter.adapter.gateway.OrderExternalGateway;
import com.ordercenter.adapter.gateway.OrderJpaEntity;
import com.ordercenter.domain.Order;
import com.ordercenter.domain.OrderFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DefaultOrderRepositoryTest {

    @Mock
    private OrderExternalGateway orderExternalGateway;

    private DefaultOrderRepository repository;
    private OrderFactory orderFactory;

    @BeforeEach
    void setUp() {
        orderFactory = new OrderFactory();
        repository = new DefaultOrderRepository(orderExternalGateway, orderFactory);
    }

    @Test
    void givenEntitiesExist_whenGetAll_thenReturnsMappedOrders() {
        UUID id = UUID.randomUUID();
        OrderJpaEntity entity = new OrderJpaEntity(id, "Order 1", "Description");
        when(orderExternalGateway.findAll()).thenReturn(List.of(entity));

        List<Order> result = repository.getAll();

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().getId()).isEqualTo(id);
        assertThat(result.getFirst().getName()).isEqualTo("Order 1");
    }

    @Test
    void givenOrder_whenSave_thenPersistsEntity() {
        UUID id = UUID.randomUUID();
        Order order = orderFactory.reconstruct(id, "Order 1", "Description");

        repository.save(order);

        ArgumentCaptor<OrderJpaEntity> captor = ArgumentCaptor.forClass(OrderJpaEntity.class);
        verify(orderExternalGateway).save(captor.capture());
        assertThat(captor.getValue().getId()).isEqualTo(id);
        assertThat(captor.getValue().getName()).isEqualTo("Order 1");
    }
}

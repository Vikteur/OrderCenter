package com.ordercenter.usecase;

import com.ordercenter.domain.Order;
import com.ordercenter.domain.OrderFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetAllOrdersUseCaseTest {

    @Mock
    private OrderRepository orderRepository;

    private GetAllOrdersUseCase getAllOrdersUseCase;

    @BeforeEach
    void setUp() {
        getAllOrdersUseCase = new GetAllOrdersUseCase(orderRepository);
    }

    @Test
    void givenOrdersExist_whenExecute_thenReturnsAllOrders() {
        OrderFactory factory = new OrderFactory();
        Order order = factory.reconstruct(UUID.randomUUID(), "Order 1", "Description 1");
        when(orderRepository.getAll()).thenReturn(List.of(order));

        List<Order> result = getAllOrdersUseCase.execute();

        assertThat(result).hasSize(1);
        assertThat(result.getFirst().getName()).isEqualTo("Order 1");
    }

    @Test
    void givenNoOrders_whenExecute_thenReturnsEmptyList() {
        when(orderRepository.getAll()).thenReturn(List.of());

        List<Order> result = getAllOrdersUseCase.execute();

        assertThat(result).isEmpty();
    }
}

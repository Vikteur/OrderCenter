package com.ordercenter.usecase;

import com.ordercenter.domain.CreateOrderRequest;
import com.ordercenter.domain.Creation;
import com.ordercenter.domain.Order;
import com.ordercenter.domain.OrderFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CreateOrderUseCaseTest {

    @Mock
    private OrderRepository orderRepository;

    private CreateOrderUseCase createOrderUseCase;

    @BeforeEach
    void setUp() {
        createOrderUseCase = new CreateOrderUseCase(orderRepository, new OrderFactory());
    }

    @Test
    void givenValidRequest_whenExecute_thenSavesAndReturnsOrder() {
        CreateOrderRequest request = CreateOrderRequest.builder()
                .name("Test Order")
                .description("Test description")
                .build();

        Creation<Order> result = createOrderUseCase.execute(request);

        assertThat(result.isValid()).isTrue();
        assertThat(result.getValue().getName()).isEqualTo("Test Order");
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    void givenInvalidRequest_whenExecute_thenDoesNotSave() {
        CreateOrderRequest request = CreateOrderRequest.builder()
                .name("")
                .description("Test description")
                .build();

        Creation<Order> result = createOrderUseCase.execute(request);

        assertThat(result.isValid()).isFalse();
        assertThat(result.getNotification().getErrors()).containsExactly("name must not be blank");
        verify(orderRepository, never()).save(any());
    }
}

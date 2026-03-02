package com.ordercenter.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class OrderFactoryTest {

    private OrderFactory orderFactory;

    @BeforeEach
    void setUp() {
        orderFactory = new OrderFactory();
    }

    @Test
    void givenValidRequest_whenCreate_thenReturnsValidCreation() {
        Creation<Order> creation = orderFactory.create(OrderMother.validRequest());

        assertThat(creation.isValid()).isTrue();
        assertThat(creation.getValue().getId()).isNotNull();
        assertThat(creation.getValue().getName()).isEqualTo("Test Order");
        assertThat(creation.getValue().getDescription()).isEqualTo("A test order description");
    }

    @Test
    void givenBlankName_whenCreate_thenReturnsInvalidCreation() {
        Creation<Order> creation = orderFactory.create(OrderMother.requestWithBlankName());

        assertThat(creation.isValid()).isFalse();
        assertThat(creation.getNotification().getErrors()).containsExactly("name must not be blank");
    }

    @Test
    void givenNullName_whenCreate_thenReturnsInvalidCreation() {
        Creation<Order> creation = orderFactory.create(OrderMother.requestWithNullName());

        assertThat(creation.isValid()).isFalse();
        assertThat(creation.getNotification().getErrors()).containsExactly("name must not be blank");
    }

    @Test
    void givenIdNameDescription_whenReconstruct_thenReturnsOrderWithGivenValues() {
        UUID id = UUID.randomUUID();

        Order order = orderFactory.reconstruct(id, "Reconstructed", "From DB");

        assertThat(order.getId()).isEqualTo(id);
        assertThat(order.getName()).isEqualTo("Reconstructed");
        assertThat(order.getDescription()).isEqualTo("From DB");
    }
}

package com.ordercenter.domain;

public final class OrderMother {

    private OrderMother() {
    }

    public static CreateOrderRequest validRequest() {
        return CreateOrderRequest.builder()
                .name("Test Order")
                .description("A test order description")
                .build();
    }

    public static CreateOrderRequest requestWithBlankName() {
        return CreateOrderRequest.builder()
                .name("")
                .description("A test order description")
                .build();
    }

    public static CreateOrderRequest requestWithNullName() {
        return CreateOrderRequest.builder()
                .name(null)
                .description("A test order description")
                .build();
    }
}

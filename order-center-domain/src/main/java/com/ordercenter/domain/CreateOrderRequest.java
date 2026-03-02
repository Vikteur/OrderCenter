package com.ordercenter.domain;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CreateOrderRequest {

    private final String name;
    private final String description;
}

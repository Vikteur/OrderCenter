package com.ordercenter.adapter.config;

import com.ordercenter.domain.OrderFactory;
import com.ordercenter.usecase.CreateOrderUseCase;
import com.ordercenter.usecase.GetAllOrdersUseCase;
import com.ordercenter.usecase.OrderRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public OrderFactory orderFactory() {
        return new OrderFactory();
    }

    @Bean
    public CreateOrderUseCase createOrderUseCase(OrderRepository orderRepository, OrderFactory orderFactory) {
        return new CreateOrderUseCase(orderRepository, orderFactory);
    }

    @Bean
    public GetAllOrdersUseCase getAllOrdersUseCase(OrderRepository orderRepository) {
        return new GetAllOrdersUseCase(orderRepository);
    }
}

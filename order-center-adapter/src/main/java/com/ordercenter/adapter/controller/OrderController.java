package com.ordercenter.adapter.controller;

import com.ordercenter.adapter.api.OrderApi;
import com.ordercenter.adapter.api.model.CreateOrderDTO;
import com.ordercenter.adapter.api.model.OrderDTO;
import com.ordercenter.adapter.mapper.OrderMapper;
import com.ordercenter.domain.CreateOrderRequest;
import com.ordercenter.domain.Creation;
import com.ordercenter.domain.Order;
import com.ordercenter.usecase.CreateOrderUseCase;
import com.ordercenter.usecase.GetAllOrdersUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class OrderController implements OrderApi {

    private final CreateOrderUseCase createOrderUseCase;
    private final GetAllOrdersUseCase getAllOrdersUseCase;

    @Override
    public ResponseEntity<List<OrderDTO>> getAllOrders() {
        List<OrderDTO> orders = getAllOrdersUseCase.execute().stream()
                .map(OrderMapper::toOrderDTO)
                .toList();
        return ResponseEntity.ok(orders);
    }

    @Override
    public ResponseEntity<OrderDTO> createOrder(CreateOrderDTO createOrderDTO) {
        CreateOrderRequest request = OrderMapper.toCreateOrderRequest(createOrderDTO);
        Creation<Order> creation = createOrderUseCase.execute(request);

        if (!creation.isValid()) {
            return ResponseEntity.badRequest().build();
        }

        OrderDTO orderDTO = OrderMapper.toOrderDTO(creation.getValue());
        return ResponseEntity.status(HttpStatus.CREATED).body(orderDTO);
    }
}

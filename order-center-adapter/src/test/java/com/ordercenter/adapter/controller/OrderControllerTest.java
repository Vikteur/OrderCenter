package com.ordercenter.adapter.controller;

import com.ordercenter.domain.Creation;
import com.ordercenter.domain.Notification;
import com.ordercenter.domain.Order;
import com.ordercenter.domain.OrderFactory;
import com.ordercenter.usecase.CreateOrderUseCase;
import com.ordercenter.usecase.GetAllOrdersUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreateOrderUseCase createOrderUseCase;

    @MockitoBean
    private GetAllOrdersUseCase getAllOrdersUseCase;

    @Test
    void givenNoOrders_whenGetAllOrders_thenReturnsEmptyList() throws Exception {
        when(getAllOrdersUseCase.execute()).thenReturn(List.of());

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void givenOrdersExist_whenGetAllOrders_thenReturnsOrders() throws Exception {
        OrderFactory factory = new OrderFactory();
        Order order = factory.reconstruct(UUID.randomUUID(), "Order 1", "Description");
        when(getAllOrdersUseCase.execute()).thenReturn(List.of(order));

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Order 1"))
                .andExpect(jsonPath("$[0].description").value("Description"));
    }

    @Test
    void givenValidData_whenCreateOrder_thenReturns201() throws Exception {
        OrderFactory factory = new OrderFactory();
        Order order = factory.reconstruct(UUID.randomUUID(), "New Order", "A description");
        Creation<Order> creation = Creation.of(order, Notification.empty());
        when(createOrderUseCase.execute(any())).thenReturn(creation);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "New Order", "description": "A description"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("New Order"));
    }

    @Test
    void givenInvalidData_whenCreateOrder_thenReturns400() throws Exception {
        Notification notification = Notification.empty();
        notification.addError("name must not be blank");
        OrderFactory factory = new OrderFactory();
        Order order = factory.reconstruct(UUID.randomUUID(), "", "A description");
        Creation<Order> creation = Creation.of(order, notification);
        when(createOrderUseCase.execute(any())).thenReturn(creation);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "", "description": "A description"}
                                """))
                .andExpect(status().isBadRequest());
    }
}

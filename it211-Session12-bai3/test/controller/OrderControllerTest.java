package com.example.bai3.controller;

import com.example.bai3.exception.GlobalExceptionHandler;
import com.example.bai3.exception.OrderNotFoundException;
import com.example.bai3.model.Order;
import com.example.bai3.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
@Import(GlobalExceptionHandler.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private OrderService orderService;

    @Test
    void getAllOrders_ReturnHttp200AndJsonArray() throws Exception {
        List<Order> orders = List.of(
                Order.builder().id(1L).customerName("Nguyen Van A").product("Laptop").quantity(1).totalAmount(15000000.0).build(),
                Order.builder().id(2L).customerName("Tran Thi B").product("Mouse").quantity(2).totalAmount(500000.0).build()
        );

        Mockito.when(orderService.getAllOrders()).thenReturn(orders);

        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").value(1L));
    }

    @Test
    void getOrderById_Found_ReturnHttp200() throws Exception {
        Order order = Order.builder()
                .id(1L)
                .customerName("Nguyen Van A")
                .product("Laptop")
                .quantity(1)
                .totalAmount(15000000.0)
                .build();

        Mockito.when(orderService.getOrderById(1L)).thenReturn(order);

        mockMvc.perform(get("/api/orders/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.customerName").value("Nguyen Van A"));
    }

    @Test
    void getOrderById_NotFound_ReturnHttp404() throws Exception {
        Mockito.when(orderService.getOrderById(999L))
                .thenThrow(new OrderNotFoundException(999L));

        mockMvc.perform(get("/api/orders/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message").value("Order not found with id: 999"));
    }

    @Test
    void addOrder_ReturnHttp201AndBodyContainsId() throws Exception {
        Order request = Order.builder()
                .customerName("Le Van C")
                .product("Keyboard")
                .quantity(1)
                .totalAmount(700000.0)
                .build();

        Order response = Order.builder()
                .id(3L)
                .customerName("Le Van C")
                .product("Keyboard")
                .quantity(1)
                .totalAmount(700000.0)
                .build();

        Mockito.when(orderService.addOrder(any(Order.class))).thenReturn(response);

        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(3L))
                .andExpect(jsonPath("$.customerName").value("Le Van C"));
    }
}

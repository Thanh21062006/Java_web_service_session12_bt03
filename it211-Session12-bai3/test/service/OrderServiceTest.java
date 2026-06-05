package com.example.bai3.service;

import com.example.bai3.exception.OrderNotFoundException;
import com.example.bai3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        List<Order> orders = orderService.getAllOrders();

        assertNotNull(orders);
        assertFalse(orders.isEmpty());
    }

    @Test
    void getOrderById_Found() {
        Order order = orderService.getOrderById(1L);

        assertNotNull(order);
        assertEquals(1L, order.getId());
        assertEquals("Nguyen Van A", order.getCustomerName());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        assertThrows(OrderNotFoundException.class, () -> orderService.getOrderById(999L));
    }

    @Test
    void addOrder_Success() {
        Order request = Order.builder()
                .customerName("Le Van C")
                .product("Keyboard")
                .quantity(1)
                .totalAmount(700000.0)
                .build();

        Order result = orderService.addOrder(request);

        assertNotNull(result);
        assertNotNull(result.getId());
        assertEquals("Le Van C", result.getCustomerName());
        assertEquals(3, orderService.getAllOrders().size());
    }

    @Test
    void updateOrder_Success() {
        Order request = Order.builder()
                .customerName("Updated Customer")
                .product("Updated Product")
                .quantity(5)
                .totalAmount(999000.0)
                .build();

        Order result = orderService.updateOrder(1L, request);

        assertEquals(1L, result.getId());
        assertEquals("Updated Customer", result.getCustomerName());
        assertEquals("Updated Product", result.getProduct());
        assertEquals(5, result.getQuantity());
        assertEquals(999000.0, result.getTotalAmount());
    }

    @Test
    void deleteOrder_RemovesElement() {
        int sizeBefore = orderService.getAllOrders().size();

        orderService.deleteOrder(1L);

        assertEquals(sizeBefore - 1, orderService.getAllOrders().size());
        assertThrows(OrderNotFoundException.class, () -> orderService.getOrderById(1L));
    }
}

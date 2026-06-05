package com.example.bai3.service;

import com.example.bai3.exception.OrderNotFoundException;
import com.example.bai3.model.Order;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public OrderService() {
        orders.add(Order.builder()
                .id(idGenerator.getAndIncrement())
                .customerName("Nguyen Van A")
                .product("Laptop")
                .quantity(1)
                .totalAmount(15000000.0)
                .build());

        orders.add(Order.builder()
                .id(idGenerator.getAndIncrement())
                .customerName("Tran Thi B")
                .product("Mouse")
                .quantity(2)
                .totalAmount(500000.0)
                .build());
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new OrderNotFoundException(id));
    }

    public Order addOrder(Order order) {
        order.setId(idGenerator.getAndIncrement());
        orders.add(order);
        return order;
    }

    public Order updateOrder(Long id, Order request) {
        Order existingOrder = getOrderById(id);

        existingOrder.setCustomerName(request.getCustomerName());
        existingOrder.setProduct(request.getProduct());
        existingOrder.setQuantity(request.getQuantity());
        existingOrder.setTotalAmount(request.getTotalAmount());

        return existingOrder;
    }

    public void deleteOrder(Long id) {
        Order existingOrder = getOrderById(id);
        orders.remove(existingOrder);
    }
}

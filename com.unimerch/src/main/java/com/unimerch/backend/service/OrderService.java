package com.unimerch.backend.service;

import com.unimerch.backend.dto.OrderRequest;
import com.unimerch.backend.model.Order;
import com.unimerch.backend.model.OrderItem;
import com.unimerch.backend.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(OrderRequest request) {
        Order order = new Order();
        order.setOrderId("ORD" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        order.setUserEmail(request.getUserEmail());
        order.setTotal(request.getTotal());
        order.setPickupLocation(request.getPickupLocation());
        order.setPickupDate(request.getPickupDate());
        order.setCreatedAt(LocalDateTime.now());
        order.setClubId(request.getClubId());
        order.setStatus(Order.Status.PENDING);

        List<OrderItem> items = request.getItems().stream().map(i -> {
            OrderItem item = new OrderItem();
            item.setProductName(i.getProductName());
            item.setSize(i.getSize());
            item.setQuantity(i.getQuantity());
            item.setPrice(i.getPrice());
            item.setOrder(order);
            return item;
        }).collect(Collectors.toList());

        order.setItems(items);
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByEmail(String email) {
        return orderRepository.findByUserEmail(email);
    }

    public List<Order> getOrdersByClubId(Long clubId) {
        return orderRepository.findByClubId(clubId);
    }

    public Order markCompleted(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(Order.Status.COMPLETED);
        return orderRepository.save(order);
    }
}
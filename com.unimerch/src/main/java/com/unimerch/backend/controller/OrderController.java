package com.unimerch.backend.controller;

import com.unimerch.backend.dto.OrderRequest;
import com.unimerch.backend.model.Order;
import com.unimerch.backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest request) {
        return ResponseEntity.ok(orderService.createOrder(request));
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/user/{email}")
    public ResponseEntity<List<Order>> getByEmail(@PathVariable String email) {
        return ResponseEntity.ok(orderService.getOrdersByEmail(email));
    }

    @GetMapping("/club/{clubId}")
    public ResponseEntity<List<Order>> getByClubId(@PathVariable Long clubId) {
        return ResponseEntity.ok(orderService.getOrdersByClubId(clubId));
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<Order> markCompleted(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.markCompleted(id));
    }
}
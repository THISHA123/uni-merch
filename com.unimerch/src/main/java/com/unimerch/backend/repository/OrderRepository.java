package com.unimerch.backend.repository;

import com.unimerch.backend.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserEmail(String userEmail);
    List<Order> findByStatus(Order.Status status);
    List<Order> findByClubId(Long clubId);
}
package com.unimerch.backend.repository;

import com.unimerch.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByClubId(Long clubId);
}
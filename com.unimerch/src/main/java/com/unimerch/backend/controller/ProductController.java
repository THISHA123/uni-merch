package com.unimerch.backend.controller;

import com.unimerch.backend.dto.ProductRequest;
import com.unimerch.backend.model.Product;
import com.unimerch.backend.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/club/{clubId}")
    public ResponseEntity<List<Product>> getByClub(@PathVariable Long clubId) {
        return ResponseEntity.ok(productService.getProductsByClub(clubId));
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody ProductRequest request) {
        return ResponseEntity.ok(productService.createProduct(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
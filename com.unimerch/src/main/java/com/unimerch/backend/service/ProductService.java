package com.unimerch.backend.service;

import com.unimerch.backend.dto.ProductRequest;
import com.unimerch.backend.model.Club;
import com.unimerch.backend.model.Product;
import com.unimerch.backend.repository.ClubRepository;
import com.unimerch.backend.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ClubRepository clubRepository;

    public List<Product> getProductsByClub(Long clubId) {
        return productRepository.findByClubId(clubId);
    }

    public Product createProduct(ProductRequest request) {
        Club club = clubRepository.findById(request.getClubId())
                .orElseThrow(() -> new RuntimeException("Club not found"));

        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setImageUrl(request.getImageUrl());
        product.setSizes(request.getSizes());
        product.setClub(club);
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
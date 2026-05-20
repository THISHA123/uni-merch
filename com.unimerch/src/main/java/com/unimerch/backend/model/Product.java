package com.unimerch.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;
    private String imageUrl;

    @ElementCollection
    @CollectionTable(name = "product_sizes",
            joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "size")
    private List<String> sizes;

    @ManyToOne
    @JoinColumn(name = "club_id")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Club club;
}
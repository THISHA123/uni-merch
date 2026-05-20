package com.unimerch.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "clubs")
public class Club {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String emoji;
    private String bannerUrl;
    private String pickupLocation;
    private String pickupDay;
    private String adminEmail;

    @OneToMany(mappedBy = "club", cascade = CascadeType.ALL)
    private List<Product> products;
}
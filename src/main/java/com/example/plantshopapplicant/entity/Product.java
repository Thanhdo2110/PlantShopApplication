package com.example.plantshopapplicant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import lombok.AccessLevel;

@Data
@Entity
@Table(name = "products")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(name = "name", nullable = false, columnDefinition = "VARCHAR(255)")
    String name;

    @Column(name = "description", columnDefinition = "TEXT")
    String description;

    @Column(name = "price", nullable = false)
    double price;

    @Column(name = "image_url", columnDefinition = "VARCHAR(500)")
    String imageUrl;

    @Column(name = "quantity", nullable = false)
    int quantity;

    @Column(name = "category", columnDefinition = "VARCHAR(100)")
    String category;

    @Column(name = "available", nullable = false)
    boolean available;
}


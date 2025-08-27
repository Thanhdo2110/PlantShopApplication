package com.example.plantshopapplicant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import lombok.AccessLevel;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "orders")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    @Column(name = "customer_name", nullable = false, columnDefinition = "VARCHAR(255)")
    String customerName;

    @Column(name = "customer_phone", nullable = false, columnDefinition = "VARCHAR(20)")
    String customerPhone;

    @Column(name = "customer_address", nullable = false, columnDefinition = "VARCHAR(500)")
    String customerAddress;

    @Column(name = "note", columnDefinition = "TEXT")
    String note;

    @Column(name = "order_date", nullable = false)
    LocalDateTime orderDate;

    @Column(name = "status", nullable = false, columnDefinition = "VARCHAR(50)")
    String status;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    List<OrderItem> items;
}

package com.example.plantshopapplicant.service;


import com.example.plantshopapplicant.entity.Order;

import java.util.List;

public interface OrderService {
    Order save(Order order);

    List<Order> findAll();

    Order findById(int id);
}


package com.example.plantshopapplicant.service;

import com.example.plantshopapplicant.entity.Order;
import com.example.plantshopapplicant.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    OrderRepository orderRepository;

    @Override
    public Order save(Order order) {
        return orderRepository.save(order);
    }
    @Override
    public List<Order> findAll() {
        return orderRepository.findAll();
    }
    @Override
    public Order findById(int id) {
        return orderRepository.findById(id).orElse(null);
    }
}

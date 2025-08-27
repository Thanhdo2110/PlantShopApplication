package com.example.plantshopapplicant.service;

import com.example.plantshopapplicant.entity.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> getAllProducts();

    Optional<Product> getProductById(int id);

    Product saveProduct(Product product);

    void deleteProduct(int id);

}

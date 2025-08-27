package com.example.plantshopapplicant.service;

import com.example.plantshopapplicant.entity.Product;
import com.example.plantshopapplicant.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    @Override
    public Optional<Product> getProductById(int id) {
        return productRepository.findById(id);
    }
    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    @Override
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

}

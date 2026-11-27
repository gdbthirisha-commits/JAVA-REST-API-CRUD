
    package com.example.test.service;

import com.example.test.entity.Product;
import com.example.test.repository.ProductRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    // CREATE
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    // READ ALL
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // READ BY ID
    public Product getProduct(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Product not found"));
    }

    // UPDATE
    public Product updateProduct(Integer id, Product product) {

        Product existing = getProduct(id);

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());

        return repository.save(existing);
    }

    // DELETE
    public void deleteProduct(Integer id) {

        Product product = getProduct(id);

        repository.delete(product);
    }
}


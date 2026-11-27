package com.example.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.test.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}

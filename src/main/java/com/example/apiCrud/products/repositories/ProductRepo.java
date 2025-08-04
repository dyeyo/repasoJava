package com.example.apiCrud.products.repositories;

import com.example.apiCrud.products.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Long> {
}

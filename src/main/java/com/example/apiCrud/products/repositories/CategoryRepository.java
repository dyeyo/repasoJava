package com.example.apiCrud.products.repositories;

import com.example.apiCrud.products.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}

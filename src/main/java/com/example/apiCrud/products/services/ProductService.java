package com.example.apiCrud.products.services;

import com.example.apiCrud.products.dtos.ProductDTO;
import java.util.List;

public interface ProductService {
    ProductDTO save(ProductDTO dto);

    List<ProductDTO> findAll();

    ProductDTO findById(Long id);

    ProductDTO update(Long id, ProductDTO dto);

    void delete(Long id);
}
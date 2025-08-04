package com.example.apiCrud.products.services.impl;

import com.example.apiCrud.products.dtos.ProductDTO;
import com.example.apiCrud.products.entities.Category;
import com.example.apiCrud.products.entities.Product;
import com.example.apiCrud.products.repositories.CategoryRepository;
import com.example.apiCrud.products.repositories.ProductRepo;
import com.example.apiCrud.products.services.ProductService;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final CategoryRepository categoryRepo;

    public ProductServiceImpl(ProductRepo productRepo, CategoryRepository categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }


    @Override
    public ProductDTO save(ProductDTO dto) {
        Product  product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        //Buscamos la categoria
        Category category = categoryRepo.findById(dto.getCategoryId())
                        .orElseThrow(()-> new RuntimeException("Categoria no existe"));
        product.setCategory(category);
        productRepo.save(product);
        dto.setId(product.getId());
        return dto;
    }

    @Override
    public List<ProductDTO> findAll() {
        return productRepo.findAll().stream()
                .map(ProductDTO::new)
                .collect(Collectors.toList());
    }

    @Override
    public ProductDTO findById(Long id) {
        Product p = productRepo.findById(id).orElseThrow(()->new RuntimeException("Producto no existe"));
        ProductDTO dto = new ProductDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setCategoryId(p.getCategory().getId());
        return  dto;
    }

    @Override
    public ProductDTO update(Long id, ProductDTO dto) {
        Product p = productRepo.findById(id).orElseThrow(()->new RuntimeException("Producto no existe"));
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setCategory(categoryRepo.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada")));
        productRepo.save(p);
        dto.setId(p.getId());
        return dto;
    }

    @Override
    public void delete(Long id) {
        Product p = productRepo.findById(id).orElseThrow(()->new RuntimeException("Producto no existe"));
        productRepo.delete(p);
    }
}

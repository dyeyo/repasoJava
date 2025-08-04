package com.example.apiCrud.products.controllers;

import com.example.apiCrud.products.dtos.ProductDTO;
import com.example.apiCrud.products.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;


    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductDTO> all() {
        return productService.findAll();
    }

    @PostMapping("/create")
    public ProductDTO cerate(@RequestBody ProductDTO dto) {
        return productService.save(dto);
    }

    @GetMapping("/{id}")
    public ProductDTO findOne(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PutMapping("/{id}/update")
    public ProductDTO update(@PathVariable Long id, @RequestBody ProductDTO dto) {
        return productService.update(id,dto);
    }

    @DeleteMapping("/{id}/delete")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}

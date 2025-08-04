package com.example.apiCrud.products.dtos;

import com.example.apiCrud.products.entities.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO  {
    private Long id;
    private String name;
    private Double price;
    private Long categoryId;

    public ProductDTO(Product p) {
        this.id = p.getId();
        this.name = p.getName();
        this.price = p.getPrice();
        this.categoryId = p.getCategory() != null ? p.getCategory().getId() : null;
    }
}

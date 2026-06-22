package org.basic.spring.controller;

import org.basic.spring.entity.ProductEntity;
import org.basic.spring.repository.ProductRepository;
import org.basic.spring.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<ProductEntity> getProductsByCategory(@RequestParam(required = false) String category) {
        return productService.getCatalogByCategory(category);
    }
}
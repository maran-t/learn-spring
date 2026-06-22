package org.basic.spring.service.impl;

import org.basic.spring.entity.ProductEntity;
import org.basic.spring.repository.ProductRepository;
import org.basic.spring.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductEntity> getCatalogByCategory(String category) {
        if (category == null) {
            return productRepository.findAll();
        }
        return productRepository.findAll()
                .stream()
                .filter(product -> product.getCategory().equals(category))
                .toList();
    }

}
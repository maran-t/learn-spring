package org.basic.spring.service;

import org.basic.spring.entity.ProductEntity;

import java.util.List;

public interface ProductService {
    public List<ProductEntity> getCatalogByCategory(String category);
}
package com.onyx.Onyx.Ecommerce.Mini.Backend.service;

import com.onyx.Onyx.Ecommerce.Mini.Backend.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> getAllProducts();
    Optional<Product> getProductById(Long id);
    Product createProduct(Product product);
    Product updateProduct(Long id, Product product);
    void deleteProduct(Long id);
}
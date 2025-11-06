package com.onyx.Onyx.Ecommerce.Mini.Backend.service.impl;

import com.onyx.Onyx.Ecommerce.Mini.Backend.model.Product;
import com.onyx.Onyx.Ecommerce.Mini.Backend.repository.ProductRepository;
import com.onyx.Onyx.Ecommerce.Mini.Backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        if (productRepository.existsById(id)) {
            product.setId(id);
            return productRepository.save(product);
        }
        return null; // You might want to throw an exception here in a real application
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
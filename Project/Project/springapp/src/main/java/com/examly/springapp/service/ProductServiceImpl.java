package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;

    public ProductServiceImpl(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    @Override
    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product getProductById(int id) {
        return productRepo.findById(id).orElse(null);
    }

    @Override
    public Product updateProduct(int id, Product product) {
        Product existing = productRepo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setProductName(product.getProductName());
        existing.setDescription(product.getDescription());
        existing.setCategory(product.getCategory());
        return productRepo.save(existing);
    }

    @Override
    public List<Product> getProductsByCategoryName(String categoryName) {
        return productRepo.findByCategory_CategoryName(categoryName);
    }

    @Override
    public List<Product> getProductByName(String productName) {
        return productRepo.findByProductName(productName);
    }
}


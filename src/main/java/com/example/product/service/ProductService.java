package com.example.product.service;

import com.example.product.model.ProductModel;
import com.example.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // create product
    public ProductModel createProduct(ProductModel product) {
        System.out.println("Received product: " + product);
        return productRepository.save(product);
    }

    // get all products
    public List<ProductModel> getAllProducts() {
        return productRepository.findAll();
    }

    // get product by id
    public ProductModel getProductById(String id) {
        return productRepository.findById(id).orElse(null);
    }

    // delete product
    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }
}
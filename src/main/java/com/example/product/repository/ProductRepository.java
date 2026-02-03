package com.example.product.repository;

import com.example.product.model.ProductModel;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface ProductRepository extends MongoRepository <ProductModel,String> {
}
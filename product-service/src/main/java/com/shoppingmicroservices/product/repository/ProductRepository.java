package com.shoppingmicroservices.product.repository;

import com.shoppingmicroservices.product.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product,String> {

}

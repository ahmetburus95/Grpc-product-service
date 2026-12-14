package com.example.product.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */

import com.example.product.Product;

public class ProductRepository {

    // TODO: Store products in an appropriate collection.
    private Map<Integer, Product> products = new HashMap<>();
    public ProductRepository() {
        for(int i=0;i<7;i++){
            Product pro = Product.newBuilder()
                    .setProductId(i)
                    .setName("a")
                    .setDescription("aaa")
                    .setPrice(3+i)
                    .setAvailable(true)
                    .setCategory("product").build();
            products.put(i, pro);
        }
    }

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        if(products.containsKey(productId)){
            return Optional.of(products.get(productId));
        }
        throw new UnsupportedOperationException("TODO: implement findById");
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        if(!products.isEmpty()){
            return products.values().stream().collect(Collectors.toList());
        }
        throw new UnsupportedOperationException("TODO: implement findAll");
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        if(!products.isEmpty()){
            return products.values().stream().filter(p -> p.getAvailable()).collect(Collectors.toList());
        }
        throw new UnsupportedOperationException("TODO: implement findAvailable");
    }
}

package com.koda.kodamovie.repositories;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.koda.kodamovie.models.Product;

@Repository
public interface ProductRepository {
    Optional<Product> findById(long id);

    boolean insertIfAbsent(Product product);
}

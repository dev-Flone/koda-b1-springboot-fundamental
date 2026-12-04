package com.koda.kodamovie.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.kodamovie.models.Product;
import com.koda.kodamovie.repositories.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository repository;

    public Optional<Product> findById(long id) {
        if (id <= 0)
            throw new IllegalArgumentException("Id <= 0");

        return repository.findById(id);
    }
}

package com.koda.kodamovie.controllers;

import java.util.Objects;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodamovie.dtos.ProductResponse;
import com.koda.kodamovie.services.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = Objects.requireNonNull(service);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> findById(@PathVariable long id) {
        // var product = service.findById(id);

        if (id <= 0)
            return ResponseEntity.badRequest().build();

        // var response = ProductResponse.from(product.get());

        // return ResponseEntity.ok(response);
        return ResponseEntity.of(
                service.findById(id)
                        .map(ProductResponse::from));
    }
}

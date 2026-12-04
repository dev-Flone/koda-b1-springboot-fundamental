package com.koda.kodamovie.repositories;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.koda.kodamovie.models.Product;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
public class InMemoryProductRespository implements ProductRepository {
    private static final Logger log = LoggerFactory.getLogger(InMemoryProductRespository.class);

    private final ConcurrentMap<Long, Product> products = new ConcurrentHashMap<>(
            Map.of(
                    1L, new Product(1L, "keyboard", new BigDecimal("30000"), 5),
                    2L, new Product(2L, "screen", new BigDecimal("30000"), 10),
                    3L, new Product(3L, "Mouse", new BigDecimal("30000"), 7),
                    4L, new Product(4L, "keyboard", new BigDecimal("30000"), 12)));

    @PostConstruct
    void initSeedData() {
        log.info("Product repository initialized with {} products", products.size());
    }

    @PreDestroy
    public void shutdown() {
        log.info("Product repository shutting down");
    }

    @Override
    public Optional<Product> findById(long id) {
        // TODO Auto-generated method stub
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public boolean insertIfAbsent(Product product) {
        // TODO Auto-generated method stub
        return products.putIfAbsent(product.id(), product) == null;
    }
}

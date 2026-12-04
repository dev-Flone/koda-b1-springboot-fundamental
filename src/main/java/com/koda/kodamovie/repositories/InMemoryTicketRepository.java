package com.koda.kodamovie.repositories;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.koda.kodamovie.models.Tickets;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
public class InMemoryTicketRepository implements TicketRepository {
    private static final Logger log = LoggerFactory.getLogger(InMemoryTicketRepository.class);

    private final ConcurrentMap<Long, Tickets> tickets = new ConcurrentHashMap<>(
            Map.of(
                    1L, new Tickets(1L, "A7X", new BigDecimal("1500000"), 5),
                    2L, new Tickets(2L, "Coldplay", new BigDecimal("1800000"), 10),
                    3L, new Tickets(3L, "Kanye West", new BigDecimal("1200000"), 7),
                    4L, new Tickets(4L, "Eminem", new BigDecimal("2500000"), 12)));

    @PostConstruct
    void initSeedData() {
        log.info("Product repository initialized with {} products", tickets.size());
    }

    @PreDestroy
    public void shutdown() {
        log.info("Product repository shutting down");
    }

    @Override
    public Optional<Tickets> findById(long id) {
        // TODO Auto-generated method stub
        return Optional.ofNullable(tickets.get(id));
    }

    @Override
    public boolean insertIfAbsent(Tickets product) {
        // TODO Auto-generated method stub
        return tickets.putIfAbsent(product.id(), product) == null;
    }

    @Override
    public List<Tickets> getAll() {
        // TODO Auto-generated method stub
        return new ArrayList<>(tickets.values());
    }
}

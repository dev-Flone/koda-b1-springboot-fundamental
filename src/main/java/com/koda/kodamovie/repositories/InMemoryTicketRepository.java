package com.koda.kodamovie.repositories;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.koda.kodamovie.models.Tickets;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
public class InMemoryTicketRepository implements TicketRepository {
    private static final Logger log = LoggerFactory.getLogger(InMemoryTicketRepository.class);

    // private final ConcurrentMap<Long, Tickets> tickets = new ConcurrentHashMap<>(
    // Map.of(
    // 1L, new Tickets(1L, "A7X", new BigDecimal("1500000"), 5),
    // 2L, new Tickets(2L, "Coldplay", new BigDecimal("1800000"), 10),
    // 3L, new Tickets(3L, "Kanye West", new BigDecimal("1200000"), 7),
    // 4L, new Tickets(4L, "Eminem", new BigDecimal("2500000"), 12)));

    private final ConcurrentMap<Long, Tickets> tickets = new ConcurrentHashMap<>();

    @PostConstruct
    void initSeedData() {
        // id = 0 Karena menggunakan method save yang dimana id nya di generate melalui
        // method idGenerator
        save(new Tickets(0L, "A7X", new BigDecimal("1800000"), 387)); // 1
        save(new Tickets(0L, "Coldplay", new BigDecimal("1500000"), 400)); // 2
        save(new Tickets(0L, "Kanye West", new BigDecimal("2100000"), 500)); // 3
        save(new Tickets(0L, "Eminem", new BigDecimal("2000000"), 278)); // 4

        log.info("Ticket repository initialized with {} tickets", tickets.size());
    }

    // Untuk Generate Id
    private final AtomicLong idGenerator = new AtomicLong();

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
    public List<Tickets> findAll() {
        // TODO Auto-generated method stub
        return new ArrayList<>(tickets.values());
    }

    @Override
    public Tickets save(Tickets ticket) {
        // TODO Auto-generated method stub
        long id = ticket.id() <= 0 ? idGenerator.incrementAndGet() : ticket.id();
        Tickets created = new Tickets(id, ticket.eventName(), ticket.price(), ticket.availableStock());

        tickets.put(id, created);

        return created;
    }
}

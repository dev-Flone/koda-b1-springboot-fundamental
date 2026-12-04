package com.koda.kodamovie.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.koda.kodamovie.models.Tickets;

@Repository
public interface TicketRepository {
    Optional<Tickets> findById(long id);

    List<Tickets> getAll();

    boolean insertIfAbsent(Tickets product);
}

package com.koda.kodamovie.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.koda.kodamovie.dtos.CreateTicketRequest;
import com.koda.kodamovie.models.Tickets;
import com.koda.kodamovie.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository repository;

    public Optional<Tickets> findById(long id) {
        if (id <= 0)
            throw new IllegalArgumentException("Id <= 0");

        return repository.findById(id);
    }

    public List<Tickets> findAll() {
        return repository.findAll();
    }

    public Tickets save(CreateTicketRequest request) {
        Tickets newTicket = new Tickets(0L, request.eventName(), request.price(), request.availableStock());

        return repository.save(newTicket);
    }
}

package com.koda.kodamovie.controllers;

import java.net.URI;
import java.util.List;
import java.util.Objects;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodamovie.dtos.CreateTicketRequest;
import com.koda.kodamovie.dtos.TicketResponse;
import com.koda.kodamovie.models.Tickets;
import com.koda.kodamovie.services.TicketService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = Objects.requireNonNull(service);
    }

    // Get All
    @GetMapping()
    public ResponseEntity<List<TicketResponse>> getAll() {
        List<TicketResponse> responses = service.findAll().stream().map(TicketResponse::from).toList();

        return ResponseEntity.ok(responses);
    }

    // Get By Id
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponse> findById(@PathVariable long id) {
        // var product = service.findById(id);

        if (id <= 0)
            return ResponseEntity.badRequest().build();

        // var response = ProductResponse.from(product.get());

        // return ResponseEntity.ok(response);
        return ResponseEntity.of(
                service.findById(id)
                        .map(TicketResponse::from));
    }

    // Create
    @PostMapping()
    public ResponseEntity<TicketResponse> create(@Valid @RequestBody CreateTicketRequest request) {
        // TODO: process POST request
        Tickets created = service.save(request);
        TicketResponse response = TicketResponse.from(created);

        URI location = URI.create("api/tickets/" + created.id());

        return ResponseEntity.created(location).body(response);
    }

}

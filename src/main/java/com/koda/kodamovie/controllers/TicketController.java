package com.koda.kodamovie.controllers;

import java.util.List;
import java.util.Objects;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodamovie.dtos.TicketResponse;
import com.koda.kodamovie.services.TicketService;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = Objects.requireNonNull(service);
    }

    @GetMapping()
    public ResponseEntity<List<TicketResponse>> getAll() {
        List<TicketResponse> responses = service.getAll().stream().map(TicketResponse::from).toList();

        return ResponseEntity.ok(responses);
    }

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
}

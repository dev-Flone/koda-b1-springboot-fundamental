package com.koda.kodamovie.dtos;

import java.math.BigDecimal;

import com.koda.kodamovie.models.Tickets;

public record TicketResponse(
        long id,
        String name,
        BigDecimal price,
        int availableStock) {
    public static TicketResponse from(Tickets product) {
        return new TicketResponse(
                product.id(),
                product.eventName(),
                product.price(),
                product.availableStock());
    }
}

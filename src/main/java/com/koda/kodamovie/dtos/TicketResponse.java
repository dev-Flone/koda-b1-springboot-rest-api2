package com.koda.kodamovie.dtos;

import java.math.BigDecimal;

import com.koda.kodamovie.models.Tickets;

public record TicketResponse(
        long id,
        String name,
        BigDecimal price,
        int availableStock) {
    public static TicketResponse from(Tickets ticket) {
        return new TicketResponse(
                ticket.id(),
                ticket.eventName(),
                ticket.price(),
                ticket.availableStock());
    };
};

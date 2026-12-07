package com.koda.kodamovie.Ticket.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.koda.kodamovie.Ticket.configs.TicketProperties;
import com.koda.kodamovie.Ticket.dtos.CreateTicketRequest;
import com.koda.kodamovie.Ticket.dtos.TicketPageResponse;
import com.koda.kodamovie.Ticket.dtos.TicketResponse;
import com.koda.kodamovie.Ticket.dtos.UpdateTicketRequest;
import com.koda.kodamovie.Ticket.exceptions.ResourceNotFoundException;
import com.koda.kodamovie.Ticket.models.Tickets;
import com.koda.kodamovie.Ticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {

    private static final int DEFAULT_LIMIT = 10;
    private static final int MAX_LIMIT = 100;

    private final TicketRepository repository;
    private final TicketProperties properties;

    // Find By Id
    public TicketResponse findById(long id) {
        if (id <= 0)
            throw new IllegalArgumentException("Invalid ticket ID");

        Tickets ticket = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + id));

        return toResponse(ticket);
    }

    // Find All
    public List<Tickets> findAll() {
        return repository.findAll();
    }

    // Save
    public TicketResponse createTicket(CreateTicketRequest request) {
        Tickets created = new Tickets(0L, request.eventName().trim(), request.price(), request.availableStock());

        return toResponse(repository.save(created));
    }

    // Update
    public TicketResponse updateTicket(long id, UpdateTicketRequest request) {
        if (id <= 0)
            throw new IllegalArgumentException("Invalid ticket ID");

        Tickets ticket = new Tickets(id, request.eventName(), request.price(), request.availableStock());

        Tickets updated = repository.update(ticket)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found with ID: " + id));

        return toResponse(updated);
    }

    // Delete
    public void deleteTicket(long id) {
        if (id <= 0)
            throw new IllegalArgumentException("Invalid ticket ID");

        if (!repository.deleteById(id))
            throw new ResourceNotFoundException("Ticket not found with ID: " + id);
    }

    // Pagination
    public TicketPageResponse<TicketResponse> getTicketAfter(Long afterId, Integer limit) {
        long cursor = (afterId == null) ? 0L : afterId;

        if (cursor < 0)
            throw new IllegalArgumentException("Id tidak boleh negatif.");

        int pageSize = (limit == null) ? DEFAULT_LIMIT : limit;

        if (pageSize <= 0 || pageSize > MAX_LIMIT)
            throw new IllegalArgumentException("limit must be beetwen 1 and " + MAX_LIMIT);

        List<Tickets> fetched = repository.findAfter(cursor, pageSize + 1);

        boolean hasMore = fetched.size() > pageSize;
        List<Tickets> sliced = hasMore ? fetched.subList(0, pageSize) : fetched;
        Long nextCursor = sliced.isEmpty() ? null : sliced.get(sliced.size() - 1).id();

        List<TicketResponse> items = sliced.stream().map(TicketResponse::from).toList();

        return new TicketPageResponse<>(items, nextCursor, hasMore);
    };

    // // Helper
    // private void validateTicket(Tickets ticket) {
    // if (ticket == null)
    // throw new IllegalArgumentException("Ticket is required");

    // if (ticket.eventName() == null || ticket.eventName().isBlank())
    // throw new IllegalArgumentException("EventName is required");

    // if (ticket.price() == null || ticket.price().compareTo(BigDecimal.ZERO) <= 0)
    // throw new IllegalArgumentException("Price must be greater than zero");

    // if (ticket.availableStock() < 0)
    // throw new IllegalArgumentException("Available stock cannot be negative");
    // }

    // Helper
    private TicketResponse toResponse(Tickets ticket) {
        return new TicketResponse(
                ticket.id(),
                ticket.eventName(),
                ticket.price(),
                ticket.availableStock());
    }
};

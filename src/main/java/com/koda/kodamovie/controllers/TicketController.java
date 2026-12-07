package com.koda.kodamovie.controllers;

import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.koda.kodamovie.dtos.CreateTicketRequest;
import com.koda.kodamovie.dtos.TicketPageResponse;
import com.koda.kodamovie.dtos.TicketResponse;
import com.koda.kodamovie.dtos.UpdateTicketRequest;
import com.koda.kodamovie.services.TicketService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = Objects.requireNonNull(service);
    }

    // Get By Id
    @GetMapping("/{id}")
    public ResponseEntity<TicketResponse> findById(@PathVariable long id) {
        // var product = service.findById(id);

        TicketResponse response = service.findById(id);
        // var response = ProductResponse.from(product.get());

        // return ResponseEntity.ok(response);
        return ResponseEntity.ok(response);
    }

    // Create
    @PostMapping()
    public ResponseEntity<TicketResponse> create(
            @Valid @RequestBody CreateTicketRequest request) {
        // TODO: process POST request
        TicketResponse created = service.createTicket(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponse> updateTicket(
            @PathVariable long id,
            @Valid @RequestBody UpdateTicketRequest request) {
        // TODO: process PUT request
        TicketResponse updated = service.updateTicket(id, request);

        return ResponseEntity.ok(updated);
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTicket(@PathVariable long id) {
        service.deleteTicket(id);

        return ResponseEntity.noContent().build();
    }

    // Pagination
    @GetMapping
    public ResponseEntity<TicketPageResponse<TicketResponse>> getTicketsAfter(
            @RequestParam(required = false) Long afterId,
            @RequestParam(required = false) Integer limit) {
        TicketPageResponse<TicketResponse> response = service.getTicketAfter(afterId, limit);

        return ResponseEntity.ok(response);
    }

}

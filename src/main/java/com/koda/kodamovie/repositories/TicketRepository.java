package com.koda.kodamovie.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.koda.kodamovie.models.Tickets;

@Repository
public interface TicketRepository {

    List<Tickets> findAll();

    Optional<Tickets> findById(long id);

    List<Tickets> findAfter(long afterId, int limit);

    Tickets save(Tickets ticket);

    boolean insertIfAbsent(Tickets ticket);

    Optional<Tickets> update(Tickets ticket);

    boolean deleteById(long id);
}

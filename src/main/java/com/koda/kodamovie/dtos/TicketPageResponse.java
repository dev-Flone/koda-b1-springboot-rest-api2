package com.koda.kodamovie.dtos;

import java.util.List;

public record TicketPageResponse<T>(
        List<T> items,
        Long nextCursor,
        boolean hasMore) {
}

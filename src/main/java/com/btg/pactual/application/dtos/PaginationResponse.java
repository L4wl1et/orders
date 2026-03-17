package com.btg.pactual.application.dtos;

import org.springframework.data.domain.Page;

public record PaginationResponse(
        int page,
        int size,
        long totalElements,
        int totalPages
) {
    public static PaginationResponse from(Page<?> page) {
        return new PaginationResponse(
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }
}

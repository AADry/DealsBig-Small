package com.example.deals_service.dto;

import java.util.Collection;

public record PageDealResponse (
        Collection<DealResponse> content,
        int page,
        int size,
        Long totalElements,
        int totalPages,
        boolean first,
        boolean last
){}
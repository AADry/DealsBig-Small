package com.example.deals_service.dto;

import java.util.List;

public record PageDealResponse (
        List<DealResponse> content,
        int page,
        int size,
        Long totalElements,
        int totalPages,
        boolean first,
        boolean last
){}
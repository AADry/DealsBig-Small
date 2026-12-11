package com.example.deals_service.dto;

import com.example.deals_service.entity.Deal;
import com.example.deals_service.entity.DealType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record DealResponse(
        Long id,
        String description,
        BigDecimal amount,
        DealType type,
        LocalDate date,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

        public static DealResponse from(Deal deal) {
            return new DealResponse(
                deal.getId(),
                deal.getDescription(),
                deal.getAmount(),
                deal.getType(),
                deal.getDate(),
                deal.getCreatedAt(),
                deal.getUpdatedAt()
            );
        }
}

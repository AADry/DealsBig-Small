package com.example.deals_service.dto;

import com.example.deals_service.entity.DealType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;


public record DealRequest(
        @NotBlank String description,
        @NotNull @Positive BigDecimal amount,
        @NotNull DealType type,
        @NotNull LocalDate date) {

}


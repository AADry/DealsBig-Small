package com.example.deals_service.controller;

import com.example.deals_service.dto.DealRequest;
import com.example.deals_service.dto.DealResponse;
import com.example.deals_service.dto.PageDealResponse;
import com.example.deals_service.entity.DealType;
import com.example.deals_service.service.DealService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/api/Deals")
public class DealController {
    private final DealService dealService;

    public DealController(DealService dealService) {
        this.dealService = dealService;
    }

    @GetMapping
    public PageDealResponse getAll(
            @RequestParam(required = false) DealType type,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "date") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDirection

    ) {
        return dealService.getDeals(type, startDate, endDate, page, size, sortBy, sortDirection);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DealResponse create(@RequestBody DealRequest request) {
        return dealService.createDeal(request);
    }

    @GetMapping("/{id}")
    public DealResponse getById(@PathVariable Long id) {
        return dealService.getDealById(id);
    }

    @PutMapping("/{id}")
    public DealResponse update(@PathVariable Long id, @Valid @RequestBody DealRequest request) {
        return dealService.updateDeal(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dealService.deleteDeal(id);
    }

}

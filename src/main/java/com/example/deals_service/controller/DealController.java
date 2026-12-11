package com.example.deals_service.controller;

import com.example.deals_service.dto.DealRequest;
import com.example.deals_service.dto.DealResponse;
import com.example.deals_service.dto.PageDealResponse;
import com.example.deals_service.entity.DealType;
import com.example.deals_service.service.DealService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.Optional;
import java.util.Set;


@RestController
@RequestMapping("/api/Deals")
public class DealController {
    private final DealService dealService;

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("date", "amount", "createdAt");

    public DealController(DealService dealService) {
        this.dealService = dealService;
    }


    @GetMapping
    public PageDealResponse getAll(
            @RequestParam(required = false) Optional<DealType> type,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Optional<LocalDate> startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Optional<LocalDate> endDate,
            @PageableDefault(page = 0, size = 10, sort = "date", direction = Sort.Direction.DESC)
            Pageable pageable

    ) {
        validateSortFields(pageable);

        return dealService.getDeals(type, startDate, endDate, pageable);
    }

    private void validateSortFields(Pageable pageable) {
        for (Sort.Order order : pageable.getSort()) {
            if (!ALLOWED_SORT_FIELDS.contains(order.getProperty())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Сортировка по полю '" + order.getProperty() + "' запрещена"
                );
            }
        }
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

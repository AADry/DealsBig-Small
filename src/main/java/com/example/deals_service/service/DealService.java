package com.example.deals_service.service;

import com.example.deals_service.dto.DealRequest;
import com.example.deals_service.dto.DealResponse;
import com.example.deals_service.dto.PageDealResponse;
import com.example.deals_service.entity.DealType;

import java.time.LocalDate;
import java.util.List;

public interface DealService {

    public PageDealResponse getDeals(DealType type, LocalDate startDate,
                                     LocalDate endDate, int page, int size,
                                     String sortBy, String sortDirection);

    public DealResponse getDealById(Long id);

    public DealResponse createDeal(DealRequest request);

    public DealResponse updateDeal(Long id, DealRequest request);

    public void deleteDeal(Long id);
}

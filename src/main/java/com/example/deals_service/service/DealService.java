package com.example.deals_service.service;

import com.example.deals_service.dto.DealRequest;
import com.example.deals_service.dto.DealResponse;
import com.example.deals_service.dto.PageDealResponse;
import com.example.deals_service.entity.DealType;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;

public interface DealService {

public PageDealResponse getDeals(Optional<DealType> type, Optional<LocalDate> startDate, Optional<LocalDate> endDate, Pageable pageable);

    public DealResponse getDealById(Long id);

    public DealResponse createDeal(DealRequest request);

    public DealResponse updateDeal(Long id, DealRequest request);

    public void deleteDeal(Long id);
}

package com.example.deals_service.service;

import com.example.deals_service.dto.DealRequest;
import com.example.deals_service.dto.DealResponse;
import com.example.deals_service.dto.PageDealResponse;
import com.example.deals_service.entity.Deal;
import com.example.deals_service.entity.DealType;
import com.example.deals_service.exception.DealNotFoundException;
import com.example.deals_service.repository.DealRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class DealServiceImpl implements DealService{

    private final DealRepository repository;

    public DealServiceImpl(DealRepository repository) {
        this.repository = repository;
    }

    @Override
    public PageDealResponse getDeals(Optional<DealType> type, Optional<LocalDate> startDate, Optional<LocalDate> endDate, Pageable pageable) {

        Specification<Deal> spec = (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (type.isPresent()) {
                predicates = cb.and(predicates, cb.equal(root.get("type"), type.get()));
            }
            if (startDate.isPresent()) {
                predicates = cb.and(predicates, cb.greaterThanOrEqualTo(root.get("date"), startDate.get()));
            }
            if (endDate.isPresent()) {
                predicates = cb.and(predicates, cb.lessThanOrEqualTo(root.get("date"), endDate.get()));
            }
            return predicates;
        };

        Page<Deal> dealPage = repository.findAll(spec, pageable);

        /*List<DealResponse> content = dealPage.getContent().stream()
                .map(DealResponse::from)
                .toList();*/
        Page<DealResponse> mappedPage = dealPage.map(DealResponse::from);

        return new PageDealResponse(
                mappedPage.getContent(),
                mappedPage.getNumber(),
                mappedPage.getSize(),
                mappedPage.getTotalElements(),
                mappedPage.getTotalPages(),
                mappedPage.isFirst(),
                mappedPage.isLast()
        );
    }

    @Override
    public DealResponse getDealById(Long id) {
        Deal deal = repository.findById(id)
                .orElseThrow(() -> new DealNotFoundException(id));
        return DealResponse.from(deal);
    }

    @Override
    public DealResponse createDeal(DealRequest request) {
        Deal deal = new Deal();
        deal.setDescription(request.description());
        deal.setAmount(request.amount());
        deal.setType(request.type());
        deal.setDate(request.date());

        Deal saved = repository.save(deal);
        return DealResponse.from(saved);
    }

    @Override
    public DealResponse updateDeal(Long id, DealRequest request) {
        Deal deal = repository.findById(id).orElseThrow(() -> new DealNotFoundException(id));

        deal.setDescription(request.description());
        deal.setAmount(request.amount());
        deal.setType(request.type());
        deal.setDate(request.date());

        Deal updated = repository.save(deal);
        return DealResponse.from(updated);
    }

    @Override
    public void deleteDeal(Long id) {
        if (!repository.existsById(id)) {
            throw new DealNotFoundException(id);
        }
        repository.deleteById(id);
    }
}

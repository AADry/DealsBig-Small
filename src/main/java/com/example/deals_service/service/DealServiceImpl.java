package com.example.deals_service.service;

import com.example.deals_service.dto.DealRequest;
import com.example.deals_service.dto.DealResponse;
import com.example.deals_service.dto.PageDealResponse;
import com.example.deals_service.entity.Deal;
import com.example.deals_service.entity.DealType;
import com.example.deals_service.exception.DealNotFoundException;
import com.example.deals_service.repository.DealRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DealServiceImpl implements DealService{

    private final DealRepository repository;

    public DealServiceImpl(DealRepository repository) {
        this.repository = repository;
    }

    @Override
    public PageDealResponse getDeals(DealType type, LocalDate startDate, LocalDate endDate, int page, int size, String sortBy, String sortDirection) {
        Sort.Direction direction = Sort.Direction.fromString(sortDirection);
        Sort sort = Sort.by(direction, sortBy);

        Pageable pageable = PageRequest.of(page, size, sort);

        Specification<Deal> spec = (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (type != null) {
                predicates = cb.and(predicates, cb.equal(root.get("type"), type));
            }
            if (startDate != null) {
                predicates = cb.and(predicates, cb.greaterThanOrEqualTo(root.get("date"), startDate));
            }
            if (endDate != null) {
                predicates = cb.and(predicates, cb.lessThanOrEqualTo(root.get("date"), endDate));
            }
            return predicates;
        };

        Page<Deal> dealPage = repository.findAll(spec, pageable);

        List<DealResponse> content = dealPage.getContent().stream()
                .map(DealResponse::from)
                .toList();

        return new PageDealResponse(
                content,
                dealPage.getNumber(),
                dealPage.getSize(),
                dealPage.getTotalElements(),
                dealPage.getTotalPages(),
                dealPage.isFirst(),
                dealPage.isLast()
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

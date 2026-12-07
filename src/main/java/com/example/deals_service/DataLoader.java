package com.example.deals_service;

import com.example.deals_service.entity.Deal;
import com.example.deals_service.entity.DealType;
import com.example.deals_service.repository.DealRepository;
import com.example.deals_service.service.DealService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final DealRepository repository;
    private final DealService dealService;

    // Внедряем репозиторий через конструктор
    public DataLoader(DealRepository repository, DealService dealService) {

        this.repository = repository;
        this.dealService = dealService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== НАЧАЛО ТЕСТА ===");

        Deal deal = new Deal();
        deal.setDescription("Тестовая покупка");
        deal.setAmount(new BigDecimal("150.50"));
        deal.setType(DealType.EXPENSE);
        deal.setDate(LocalDate.now());
        deal.setCreatedAt(LocalDateTime.now());
        deal.setUpdatedAt(LocalDateTime.now());

        Deal saved = repository.save(deal);
        System.out.println("Сохранено успешно!");

        System.out.println("Удаляем"  + saved.getId());
        //dealService.deleteDeal(saved.getId());

        repository.findAll().forEach(d ->
                System.out.println("ID: " + d.getId() + ", Сумма: " + d.getAmount())
        );

        System.out.println("=== КОНЕЦ ТЕСТА ===");
    }
}
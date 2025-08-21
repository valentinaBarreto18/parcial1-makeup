package com.example.makeupapi.service;

import com.example.makeupapi.model.CreateMakeupRequest;
import com.example.makeupapi.model.Makeup;
import com.example.makeupapi.model.UpdateMakeupRequest;
import com.example.makeupapi.repository.MakeupRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class MakeupServiceImpl implements MakeupService {

    private final MakeupRepository repository;

    public MakeupServiceImpl(MakeupRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Makeup> create(CreateMakeupRequest request) {
        Makeup makeup = new Makeup(
                null,
                request.name(),
                request.brand(),
                request.category(),
                request.price(),
                request.description(),
                request.stock(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        return repository.save(makeup);
    }

    @Override
    public Mono<Makeup> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Flux<Makeup> findAll() {
        return repository.findAll();
    }

    @Override
    public Mono<Makeup> update(Long id, UpdateMakeupRequest request) {
        return repository.findById(id)
                .flatMap(existing -> {
                    Makeup updated = new Makeup(
                            existing.id(),
                            request.name() != null ? request.name() : existing.name(),
                            request.brand() != null ? request.brand() : existing.brand(),
                            request.category() != null ? request.category() : existing.category(),
                            request.price() != null ? request.price() : existing.price(),
                            request.description() != null ? request.description() : existing.description(),
                            request.stock() != null ? request.stock() : existing.stock(),
                            existing.createdAt(),
                            LocalDateTime.now()
                    );
                    return repository.save(updated);
                });
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }

    @Override
    public Flux<Makeup> findByCategory(Makeup.MakeupCategory category) {
        return repository.findByCategory(category.name());
    }

    @Override
    public Flux<Makeup> findByBrand(String brand) {
        return repository.findByBrandIgnoreCase(brand);
    }

    @Override
    public Flux<Makeup> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return repository.findByPriceBetween(minPrice, maxPrice);
    }

    @Override
    public Flux<Makeup> findByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Flux<Makeup> findAvailableProducts() {
        return repository.findAvailableProducts();
    }

    @Override
    public Mono<Long> countByCategory(Makeup.MakeupCategory category) {
        return repository.countByCategory(category.name());
    }
}
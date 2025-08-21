package com.example.makeupapi.service;

import com.example.makeupapi.model.CreateMakeupRequest;
import com.example.makeupapi.model.Makeup;
import com.example.makeupapi.model.UpdateMakeupRequest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public interface MakeupService {
    Mono<Makeup> create(CreateMakeupRequest request);
    Mono<Makeup> findById(Long id);
    Flux<Makeup> findAll();
    Mono<Makeup> update(Long id, UpdateMakeupRequest request);
    Mono<Void> deleteById(Long id);
    Flux<Makeup> findByCategory(Makeup.MakeupCategory category);
    Flux<Makeup> findByBrand(String brand);
    Flux<Makeup> findByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);
    Flux<Makeup> findByName(String name);
    Flux<Makeup> findAvailableProducts();
    Mono<Long> countByCategory(Makeup.MakeupCategory category);
}
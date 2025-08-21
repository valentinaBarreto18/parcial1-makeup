package com.example.makeupapi.repository;

import com.example.makeupapi.model.Makeup;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Repository
public interface MakeupRepository extends ReactiveCrudRepository<Makeup, Long> {

    @Query("SELECT * FROM makeup WHERE category = :category")
    Flux<Makeup> findByCategory(String category);

    @Query("SELECT * FROM makeup WHERE brand ILIKE :brand")
    Flux<Makeup> findByBrandIgnoreCase(String brand);

    @Query("SELECT * FROM makeup WHERE price BETWEEN :minPrice AND :maxPrice")
    Flux<Makeup> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);

    @Query("SELECT * FROM makeup WHERE name ILIKE %:name%")
    Flux<Makeup> findByNameContainingIgnoreCase(String name);

    @Query("SELECT * FROM makeup WHERE stock > 0")
    Flux<Makeup> findAvailableProducts();

    @Query("SELECT COUNT(*) FROM makeup WHERE category = :category")
    Mono<Long> countByCategory(String category);
}
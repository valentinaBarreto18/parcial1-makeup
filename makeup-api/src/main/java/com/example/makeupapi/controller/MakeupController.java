package com.example.makeupapi.controller;

import com.example.makeupapi.model.CreateMakeupRequest;
import com.example.makeupapi.model.Makeup;
import com.example.makeupapi.model.Makeup.MakeupCategory; // ← AGREGAR ESTA LÍNEA
import com.example.makeupapi.model.UpdateMakeupRequest;
import com.example.makeupapi.service.MakeupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/makeup")
@CrossOrigin(origins = "*")
public class MakeupController {

    private final MakeupService service;

    public MakeupController(MakeupService service) {
        this.service = service;
    }

    // ✅ CAMBIAR: Quitar "/crear"
    @PostMapping
    public Mono<ResponseEntity<Makeup>> create(@Valid @RequestBody CreateMakeupRequest request) {
        return service.create(request)
                .map(makeup -> ResponseEntity.status(HttpStatus.CREATED).body(makeup));
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Makeup>> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping
    public Flux<Makeup> findAll() {
        return service.findAll();
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Makeup>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateMakeupRequest request
    ) {
        return service.update(id, request)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable Long id) {
        return service.findById(id)
                .flatMap(existing -> service.deleteById(id)
                        .then(Mono.just(ResponseEntity.noContent().<Void>build())))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // ✅ CAMBIAR: Usar solo MakeupCategory (sin Makeup.)
    @GetMapping("/category/{category}")
    public Flux<Makeup> findByCategory(@PathVariable MakeupCategory category) {
        return service.findByCategory(category);
    }

    @GetMapping("/brand/{brand}")
    public Flux<Makeup> findByBrand(@PathVariable String brand) {
        return service.findByBrand(brand);
    }

    @GetMapping("/price")
    public Flux<Makeup> findByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice
    ) {
        return service.findByPriceRange(minPrice, maxPrice);
    }

    @GetMapping("/search")
    public Flux<Makeup> findByName(@RequestParam String name) {
        return service.findByName(name);
    }

    @GetMapping("/available")
    public Flux<Makeup> findAvailableProducts() {
        return service.findAvailableProducts();
    }

    // ✅ CAMBIAR: Usar solo MakeupCategory (sin Makeup.)
    @GetMapping("/category/{category}/count")
    public Mono<Long> countByCategory(@PathVariable MakeupCategory category) {
        return service.countByCategory(category);
    }
}
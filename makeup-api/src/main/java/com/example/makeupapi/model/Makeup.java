package com.example.makeupapi.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table("makeup")
public record Makeup(
        @Id
        Long id,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 255, message = "El nombre no puede exceder 255 caracteres")
        String name,

        @NotBlank(message = "La marca es obligatoria")
        @Size(max = 255, message = "La marca no puede exceder 255 caracteres")
        String brand,

        @NotNull(message = "La categoría es obligatoria")
        MakeupCategory category,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
        @Digits(integer = 8, fraction = 2, message = "El precio debe tener máximo 8 dígitos enteros y 2 decimales")
        BigDecimal price,

        @Size(max = 1000, message = "La descripción no puede exceder 1000 caracteres")
        String description,

        @NotNull(message = "El stock es obligatorio")
        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer stock,

        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public enum MakeupCategory {
        LABIOS, OJOS, ROSTRO, UNAS, CEJAS, BASE, CORRECTOR, POLVO
    }
}
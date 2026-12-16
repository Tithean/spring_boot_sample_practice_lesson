package kh.edu.istad.ecommerce.dto;

import java.math.BigDecimal;

public record ProductAddDto(
        String skuCode,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Boolean isAvailable
) {
}
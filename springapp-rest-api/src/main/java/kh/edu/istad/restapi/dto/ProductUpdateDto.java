package kh.edu.istad.restapi.dto;

import java.math.BigDecimal;

public record ProductUpdateDto(
        String skuCode,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Boolean isAvailable
) {
}
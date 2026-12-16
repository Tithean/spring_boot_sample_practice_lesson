package kh.edu.istad.ecommerce.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductDto(
        UUID id,
        String skuCode,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Boolean isAvailable
) {
}

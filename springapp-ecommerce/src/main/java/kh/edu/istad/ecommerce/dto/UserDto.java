package kh.edu.istad.ecommerce.dto;

import java.util.UUID;

public record UserDto(
        UUID id,
        String fullName
) {
}

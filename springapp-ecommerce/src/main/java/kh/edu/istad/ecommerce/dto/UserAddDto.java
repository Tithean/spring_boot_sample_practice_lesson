package kh.edu.istad.ecommerce.dto;

public record UserAddDto(
        String username,
        String password,
        String fullName
) {
}

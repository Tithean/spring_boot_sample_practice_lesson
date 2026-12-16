package kh.edu.istad.restapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserAddDto(
        @NotBlank
        @Size(min = 5, max = 32)
        String username,

        @NotBlank
        @Size(min = 8, max = 50)
        String password,

        @NotBlank
        @Size(min = 5, max = 50)
        String fullName
) {
}

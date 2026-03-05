package org.example.apiexam.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "username obligatori") String username,
        @NotBlank(message = "password obligatori") String password
) {
}

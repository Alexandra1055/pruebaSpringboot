package org.example.apiexam.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateBocataRequest(
        @NotBlank(message = "El nom és obligatori") String name,
        @NotNull(message = "El preu és obligatori") @Positive(message = "El preu ha de ser positiu") Double price,
        @NotNull(message = "Has de seleccionar un bread") Long breadId
) {
}

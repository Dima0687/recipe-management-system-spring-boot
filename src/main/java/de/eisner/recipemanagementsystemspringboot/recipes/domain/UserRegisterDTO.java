package de.eisner.recipemanagementsystemspringboot.recipes.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRegisterDTO(
        @NotBlank
        @Pattern(regexp = ".*@.*\\..*", message = "Email must contain @ and .") // for hyperskill
        String email,

        @NotBlank
        @Size(min = 8, message = "Password must be at least 8 characters")
        String password
) {
}

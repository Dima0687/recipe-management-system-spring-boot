package de.eisner.recipemanagementsystemspringboot.recipes.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record RecipeRequestDTO(
        @NotBlank String category,
        @NotBlank String name,
        @NotBlank String description,
        @NotEmpty List<@NotBlank String> ingredients,
        @NotEmpty List<@NotBlank String> directions
) {
}

package de.eisner.recipemanagementsystemspringboot.recipes.domain;

import java.time.LocalDateTime;
import java.util.List;

public interface RecipeDTO {
    String getCategory();

    LocalDateTime getDate();

    String getName();

    String getDescription();

    List<String> getIngredients();

    List<String> getDirections();
}

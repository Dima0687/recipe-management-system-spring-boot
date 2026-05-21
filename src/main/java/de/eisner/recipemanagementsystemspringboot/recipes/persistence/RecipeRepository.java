package de.eisner.recipemanagementsystemspringboot.recipes.persistence;

import de.eisner.recipemanagementsystemspringboot.recipes.domain.Recipe;
import de.eisner.recipemanagementsystemspringboot.recipes.domain.RecipeDTO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.SequencedCollection;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    Optional<RecipeDTO> findRecipeById(Long id);

    SequencedCollection<RecipeDTO> findAllByCategoryIgnoreCaseOrderByDateDesc(String category);

    SequencedCollection<RecipeDTO> findAllProjectedBy();

    SequencedCollection<RecipeDTO> findAllByNameContainsIgnoreCaseOrderByDateDesc(String name);
}

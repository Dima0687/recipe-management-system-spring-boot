package de.eisner.recipemanagementsystemspringboot.recipes.service;

import de.eisner.recipemanagementsystemspringboot.recipes.domain.Account;
import de.eisner.recipemanagementsystemspringboot.recipes.domain.Recipe;
import de.eisner.recipemanagementsystemspringboot.recipes.domain.RecipeDTO;
import de.eisner.recipemanagementsystemspringboot.recipes.domain.RecipeRequestDTO;
import de.eisner.recipemanagementsystemspringboot.recipes.persistence.AccountRepository;
import de.eisner.recipemanagementsystemspringboot.recipes.persistence.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.SequencedCollection;

@Service
@Transactional(readOnly = true)
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final AccountRepository userRepository;

    @Autowired
    public RecipeService(RecipeRepository recipeRepository, AccountRepository userRepository) {
        this.recipeRepository = recipeRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Map<String, Long> saveRecipe(RecipeRequestDTO recipeRequest, String currentUserEmail) {
        Account author = userRepository.findByEmail(currentUserEmail)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));

        Recipe newRecipe = Recipe.createRecipe(recipeRequest, author);

        Recipe savedRecipe = recipeRepository.save(newRecipe);

        return Map.of("id", savedRecipe.getId());
    }

    public Optional<RecipeDTO> getRecipe(Long id) {
        return recipeRepository.findRecipeById(id);
    }

    public SequencedCollection<RecipeDTO> getRecipes() {
        return Collections.unmodifiableSequencedCollection(recipeRepository.findAllProjectedBy());
    }

    public SequencedCollection<RecipeDTO> searchByCategory(String category) {
        return recipeRepository.findAllByCategoryIgnoreCaseOrderByDateDesc(category);
    }

    public SequencedCollection<RecipeDTO> searchByName(String name) {
        return recipeRepository.findAllByNameContainsIgnoreCaseOrderByDateDesc(name);
    }

    @Transactional
    public void updateRecipe(Long id, RecipeRequestDTO recipeRequest, String currentUserEmail) {

        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recipe isn't existing!"));

        if (!recipe.getAuthor().getEmail().equals(currentUserEmail)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You're not the author of this recipe!");
        }

        recipe.update(recipeRequest);
    }

    @Transactional
    public void deleteRecipe(Long id, String currentUserEmail) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Recipe isn't existing!"));

        if (!recipe.getAuthor().getEmail().equals(currentUserEmail)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You're not the author of this recipe!");
        }

        recipeRepository.deleteById(id);
    }
}

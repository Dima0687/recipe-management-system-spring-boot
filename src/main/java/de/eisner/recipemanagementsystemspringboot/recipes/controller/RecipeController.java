package de.eisner.recipemanagementsystemspringboot.recipes.controller;

import de.eisner.recipemanagementsystemspringboot.recipes.domain.RecipeRequestDTO;
import de.eisner.recipemanagementsystemspringboot.recipes.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/api/recipe")
public class RecipeController {

    private final RecipeService recipeService;

    @Autowired
    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @PostMapping("/new")
    public ResponseEntity<?> createRecipe(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody RecipeRequestDTO recipeRequest
    ) {
        return ResponseEntity.ok(recipeService.saveRecipe(recipeRequest, userDetails.getUsername()));
    }

    @GetMapping
    public ResponseEntity<?> getRecipes() {
        return ResponseEntity.ok(recipeService.getRecipes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRecipe(@PathVariable Long id) {
        return recipeService.getRecipe(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping({"/search", "/search/"})
    public ResponseEntity<?> searchRecipes(@RequestParam Map<String, String> params) {
        Set<String> validParams = Set.of("category", "name");

        if (params.size() != 1 || !validParams.containsAll(params.keySet())) {
            return ResponseEntity.badRequest().build();
        }

        boolean hasName = params.containsKey("name") && !params.get("name").isBlank();

        if (hasName) {
            return ResponseEntity.ok(recipeService.searchByName(params.get("name")));
        } else {
            return ResponseEntity.ok(recipeService.searchByCategory(params.get("category")));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRecipe(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long id,
            @Valid @RequestBody RecipeRequestDTO recipeRequest
    ) {
        recipeService.updateRecipe(id, recipeRequest, userDetails.getUsername());

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRecipe(@AuthenticationPrincipal UserDetails userDetails,
                                          @PathVariable Long id) {
        recipeService.deleteRecipe(id, userDetails.getUsername());

        return ResponseEntity.noContent().build();
    }
}

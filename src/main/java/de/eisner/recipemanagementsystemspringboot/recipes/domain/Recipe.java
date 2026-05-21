package de.eisner.recipemanagementsystemspringboot.recipes.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "recipes")
@EntityListeners(AuditingEntityListener.class)
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String category = "Uncategorized";

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime date;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotBlank
    @Column(nullable = false, length = 1000)
    private String description;

    @NotEmpty
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "recipe_ingredients",
            joinColumns = @JoinColumn(name = "recipe_id", nullable = false)
    )
    @Column(name = "ingredients", nullable = false)
    private List<String> ingredients = new ArrayList<>();

    @NotEmpty
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "recipe_directions",
            joinColumns = @JoinColumn(name = "recipe_id", nullable = false)
    )
    @Column(name = "directions", nullable = false)
    private List<String> directions = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false, updatable = false)
    private Account author;

    public Recipe(String category, String name, String description,
                  List<String> ingredients, List<String> directions, Account author) {

        this.category = Objects.requireNonNull(
                category.isBlank() ? "Uncategorized" : category, "Category can't be null!");

        this.name = Objects.requireNonNull(name, "Name can't be null!");
        this.description = Objects.requireNonNull(description, "Description can't be null");

        this.ingredients = Objects.requireNonNull(ingredients, "Ingredients list can't be null!");
        this.directions = Objects.requireNonNull(directions, "Directions list can't be null!");
        this.author = Objects.requireNonNull(author, "Author can't be null!");
    }

    public void update(RecipeRequestDTO recipeRequest) {
        this.category = recipeRequest.category();
        this.name = recipeRequest.name();
        this.description = recipeRequest.description();

        this.ingredients.clear();
        this.ingredients.addAll(recipeRequest.ingredients());

        this.directions.clear();
        this.directions.addAll(recipeRequest.directions());
    }

    public static Recipe createRecipe(RecipeRequestDTO recipeRequest, Account author) {
        return new Recipe(
                recipeRequest.category(),
                recipeRequest.name(),
                recipeRequest.description(),
                recipeRequest.ingredients(),
                recipeRequest.directions(),
                author
        );
    }
}

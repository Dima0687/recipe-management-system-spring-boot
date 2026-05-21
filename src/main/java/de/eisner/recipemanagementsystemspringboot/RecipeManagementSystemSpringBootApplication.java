package de.eisner.recipemanagementsystemspringboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class RecipeManagementSystemSpringBootApplication {

    public static void main(String[] args) {
        SpringApplication.run(RecipeManagementSystemSpringBootApplication.class, args);
    }

}

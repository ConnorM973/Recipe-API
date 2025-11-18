package com.example.recipe.controllers;

import com.example.recipe.exceptions.RecipeNotFoundException;
import com.example.recipe.model.Recipe;
import com.example.recipe.respository.RecipeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    private final RecipeRepository recipeRepository;

    public RecipeController(RecipeRepository recipeRepository) {
        this.recipeRepository = recipeRepository;
    }

    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recipe> getRecipeById(@PathVariable Long id) {
        Recipe recipe = recipeRepository.findById(id)
                .orElseThrow(() -> new RecipeNotFoundException(id));
        return ResponseEntity.ok(recipe);
    }

    @GetMapping("/ratings/{rating}")
    public List<Recipe> getRecipeByMinimumRating(@PathVariable Double rating) {
        return recipeRepository.findByRatingGreaterThanEqual(rating);
    }

    @GetMapping("/nameandratingsearch")
    public List<Recipe> getRecipeByNameAndRating(
            @RequestParam String name,
            @RequestParam Double rating
    ) {
        return recipeRepository.findByNameContainingIgnoreCaseAndRatingGreaterThanEqual(name,rating);
    }

    @GetMapping("/username/{userName}")
    public List<Recipe> getRecipeByUserName(@PathVariable String userName) {
        return recipeRepository.findByUserNameContainingIgnoreCase(userName);
    }

    @PostMapping
    public ResponseEntity<?> createRecipe(@RequestBody Recipe recipe) {
        if(recipeRepository.findByNameContainingIgnoreCase(recipe.getName())==null){
        Recipe saved = recipeRepository.save(recipe);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);}
        else{
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("A recipe for this dish was already submitted ");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recipe> updateRecipe(@PathVariable Long id, @RequestBody Recipe updated) {
        return recipeRepository.findById(id)
                .map(recipe -> {
                    recipe.setName(updated.getName());
                    recipe.setDescription(updated.getDescription());
                    return ResponseEntity.ok(recipeRepository.save(recipe));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable Long id) {
        return recipeRepository.findById(id)
                .map(recipe -> {
                    recipeRepository.delete(recipe);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

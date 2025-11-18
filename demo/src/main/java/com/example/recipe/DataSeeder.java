package com.example.recipe;


import com.example.recipe.model.Ingredient;
import com.example.recipe.model.Recipe;
import com.example.recipe.model.Review;
import com.example.recipe.respository.RecipeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RecipeRepository recipeRepository;

    public DataSeeder(RecipeRepository recipeRepository){
        this.recipeRepository=recipeRepository;
    }

    @Override
    public void run(String... args) {
        if (recipeRepository.count() == 0) {
            Recipe recipe = new Recipe("Pancakes", "Fluffy pancakes", 7.2,"bob");
            recipe.addIngredient(new Ingredient("Milk", 1.5, "cups"));
            recipe.addIngredient(new Ingredient("Flour", 2, "cups"));
            recipe.addIngredient(new Ingredient("Eggs", 2, "pcs"));
            recipe.addReview(new Review("jim","7/10. Pancakes too fluffy for my liking"));
            recipe.addReview(new Review("sarah","Perfection."));

            Recipe recipe2 = new Recipe("Chocolate Chip Pancakes", "Choco chip pancakes", 9.3,"connor");
            recipe2.addIngredient(new Ingredient("Milk", 1.5, "cups"));
            recipe2.addIngredient(new Ingredient("Flour", 2, "cups"));
            recipe2.addIngredient(new Ingredient("Eggs", 2, "pcs"));
            recipe2.addIngredient(new Ingredient("Milk", 1.5, "cups"));
            recipe2.addIngredient(new Ingredient("Chocolate chips",1,"cups"));
            recipe2.addReview(new Review("johnny","A family favorite"));
            recipe2.addReview(new Review("sarah","The chocolate chips were a great addition"));

            Recipe recipe3 = new Recipe("Crepes", "Delicious Crepes", 9.9,"connor");
            recipe3.addIngredient(new Ingredient("Milk", 1.25, "cups"));
            recipe3.addIngredient(new Ingredient("Flour", 1.75, "cups"));
            recipe3.addIngredient(new Ingredient("Eggs", 2, "pcs"));
            recipe3.addIngredient(new Ingredient("Milk", 1.75, "cups"));
            recipe3.addIngredient(new Ingredient("Sugar",1,"tbsp"));
            recipe3.addIngredient(new Ingredient("Butter",1,"stick"));
            recipe3.addReview(new Review("stewart","Tres bien!"));
            recipe3.addReview(new Review("julia","Life changing"));



            System.out.println("Seeded recipe: " + recipe.getName());
            recipeRepository.save(recipe);
            System.out.println("Seeded recipe 2: " + recipe2.getName());
            recipeRepository.save(recipe2);
            System.out.println("Seeded recipe 3: " + recipe3.getName());
            recipeRepository.save(recipe3);

        }
    }
}


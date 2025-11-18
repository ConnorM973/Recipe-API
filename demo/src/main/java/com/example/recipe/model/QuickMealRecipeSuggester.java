package com.example.recipe.model;

import org.springframework.stereotype.Component;

@Component
public class QuickMealRecipeSuggester implements RecipeSuggester{
    @Override
    public RecipePreview suggest(){
        return new RecipePreview(
                "10-Minute Garlic Noodles", "Fast skillet noodles tossed with garlic, butter, soy, and scallions"
        );
    }
}

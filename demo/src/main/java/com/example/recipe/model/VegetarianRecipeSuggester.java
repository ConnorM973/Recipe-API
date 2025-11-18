package com.example.recipe.model;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class VegetarianRecipeSuggester implements RecipeSuggester{
    @Override
    public RecipePreview suggest(){
        return new RecipePreview(
                "Roasted Veggie Bowl","Sheet-pan roasted vegetables over quinoa with a lemon-tahini drizzle."
        );
    }
}

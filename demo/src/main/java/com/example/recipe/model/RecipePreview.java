package com.example.recipe.model;

public class RecipePreview {
    private final String name;
    private final String description;

    public RecipePreview(String name, String description){
        this.name=name;
        this.description=description;
    }

    public String summary(){
        return name + " - " + description;
    }
}

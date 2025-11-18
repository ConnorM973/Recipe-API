package com.example.recipe.model;

import org.springframework.stereotype.Component;

@Component
public class RecipePrinter {

    private final RecipeSuggester recipeSuggester;
    private final String appName;

    public RecipePrinter(RecipeSuggester recipeSuggester, String appName){
        this.recipeSuggester=recipeSuggester;
        this.appName=appName;
    }

    public String printSuggestion() {
        return "[" + appName + "] Try this: " + recipeSuggester.suggest().summary();
    }

}

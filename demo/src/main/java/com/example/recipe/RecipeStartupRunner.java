//package com.example.recipe;
//
//import com.example.recipe.model.RecipePrinter;
//import com.example.recipe.model.RecipeSuggester;
//import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//public class RecipeStartupRunner implements CommandLineRunner{
//
//    private final RecipePrinter printer;
//    private final RecipeSuggester quickMealSuggester;
//
//    public RecipeStartupRunner(RecipePrinter printer, @Qualifier("quickMealRecipeSuggester") RecipeSuggester quickMealSuggester){
//        this.printer=printer;
//        this.quickMealSuggester=quickMealSuggester;
//    }
//    @Override
//    public void run(String... args) {
//        System.out.println(printer.printSuggestion());
//        System.out.println("Override: " + quickMealSuggester.suggest().summary());
//    }
//
//}

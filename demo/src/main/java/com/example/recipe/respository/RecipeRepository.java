package com.example.recipe.respository;

import com.example.recipe.model.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    // Finds recipes whose name contains the given keyword (case-insensitive)
    List<Recipe> findByNameContainingIgnoreCase(String keyword);
    List<Recipe> findByRatingGreaterThanEqual(Double rating);
    List<Recipe> findByNameContainingIgnoreCaseAndRatingGreaterThanEqual(String name,Double rating);
    List<Recipe> findByUserNameContainingIgnoreCase(String userName);
}

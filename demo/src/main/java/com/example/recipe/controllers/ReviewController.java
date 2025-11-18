package com.example.recipe.controllers;

import com.example.recipe.exceptions.RecipeNotFoundException;
import com.example.recipe.model.Recipe;
import com.example.recipe.model.Review;
import com.example.recipe.respository.IngredientRepository;
import com.example.recipe.respository.RecipeRepository;
import com.example.recipe.respository.ReviewRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewRepository reviewRepository;
    private final RecipeRepository recipeRepository;

    public ReviewController(ReviewRepository reviewRepository, RecipeRepository recipeRepository){
        this.reviewRepository=reviewRepository;
        this.recipeRepository=recipeRepository;
    }

    @GetMapping
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @GetMapping("/username/{userName}")
    public List<Review> getReviewByUserName(@PathVariable String userName) {
        return reviewRepository.findByUserNameContainingIgnoreCase(userName);
    }

    @PostMapping
    public ResponseEntity<?> createReview(@RequestBody Review review) {
        if (review.getUserName().equalsIgnoreCase(review.getRecipe().getUserName())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("You can't review the recipe you submitted! That's a conflict of interest!");
        }
        else {
            Review saved = reviewRepository.save(review);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id) {
        return reviewRepository.findById(id)
                .map(review -> {
                    reviewRepository.delete(review);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}

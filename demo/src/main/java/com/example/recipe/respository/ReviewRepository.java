package com.example.recipe.respository;

import com.example.recipe.model.Recipe;
import com.example.recipe.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long>  {
    List<Review> findByUserNameContainingIgnoreCase(String userName);
}

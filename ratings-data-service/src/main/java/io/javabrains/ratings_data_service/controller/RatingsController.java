package io.javabrains.ratings_data_service.controller;

import io.javabrains.ratings_data_service.model.Rating;
import io.javabrains.ratings_data_service.model.UserRating;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/ratingsdata")
public class RatingsController {
    @GetMapping("/users/{userId}")
    public UserRating getRatings(@PathVariable String userId) {

        List<Rating> ratings = Arrays.asList(
                new Rating("123", 4),
                new Rating("456", 3)
        );

        return new UserRating(userId, ratings);
    }

}

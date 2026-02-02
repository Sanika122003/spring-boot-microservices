package io.javabrains.movie_catalog_service.client;

import io.javabrains.movie_catalog_service.model.UserRating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ratings-data-service")
public interface RatingsDataClient {
    @GetMapping("/ratingsdata/users/{userId}")
    UserRating getUserRating(@PathVariable("userId") String userId);
}

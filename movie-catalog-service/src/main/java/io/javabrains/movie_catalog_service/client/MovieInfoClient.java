package io.javabrains.movie_catalog_service.client;

import io.javabrains.movie_catalog_service.model.Movie;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "movie-info-service")
public interface MovieInfoClient {
    @GetMapping("/movies/{movieId}")
    Movie getMovie(@PathVariable("movieId") String movieId);

}

package io.javabrains.movie_catalog_service.controller;

import io.javabrains.movie_catalog_service.client.MovieInfoClient;
import io.javabrains.movie_catalog_service.client.RatingsDataClient;
import io.javabrains.movie_catalog_service.model.CatalogItem;
import io.javabrains.movie_catalog_service.model.Movie;
import io.javabrains.movie_catalog_service.model.UserRating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/catalog")
public class MovieCatalogController {
    @Autowired
    private MovieInfoClient movieInfoClient;

    @Autowired
    private RatingsDataClient ratingsDataClient;

    @GetMapping("/{userId}")
    public List<CatalogItem> getCatalog(@PathVariable String userId) {

        UserRating userRating = ratingsDataClient.getUserRating(userId);

        return userRating.getRatings().stream()
                .map(rating -> {
                    Movie movie = movieInfoClient.getMovie(rating.getMovieId());
                    return new CatalogItem(movie.getName(), rating.getRating());
                })
                .collect(Collectors.toList());
    }


    }


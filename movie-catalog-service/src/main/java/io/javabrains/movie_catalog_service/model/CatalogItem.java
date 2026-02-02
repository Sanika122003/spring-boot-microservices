package io.javabrains.movie_catalog_service.model;

public class CatalogItem {
    private String name;
    private int rating;

    public CatalogItem() {}

    public CatalogItem(String name, int rating) {
        this.name = name;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public int getRating() {
        return rating;
    }
}

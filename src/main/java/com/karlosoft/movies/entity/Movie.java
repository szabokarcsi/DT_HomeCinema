package com.karlosoft.movies.entity;

import jakarta.persistence.*;

@Entity
@Table(name="movie")
public class Movie {

    public Movie(){}

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name="title")
    private String title;

    @Column(name="released")
    private int released;

    @Column(name="director")
    private String director;

    @Column(name="imdb_rating")
    private double imdbRating;

    @Column(name="description")
    private String description;

    public Movie(int id, String title, int released, String director, double imdbRating, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.released = released;
        this.director = director;
        this.imdbRating = imdbRating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleased() {
        return released;
    }

    public void setReleased(int released) {
        this.released = released;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public double getImdbRating() {
        return imdbRating;
    }

    public void setImdbRating(double imdbRating) {
        this.imdbRating = imdbRating;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

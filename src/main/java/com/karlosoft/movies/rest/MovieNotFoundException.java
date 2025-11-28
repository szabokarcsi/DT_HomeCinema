package com.karlosoft.movies.rest;

public class MovieNotFoundException extends RuntimeException {
    public MovieNotFoundException(String message) {

        super(message);
    }
}

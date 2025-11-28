package com.karlosoft.movies.rest;

import com.karlosoft.movies.entity.Movie;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class MovieExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<MovieErrorResponse> movieNotFound(MovieNotFoundException e) {
        MovieErrorResponse response = new MovieErrorResponse();
        response.setMessage(e.getMessage());
        response.setTimeStamp(System.currentTimeMillis());
        response.setStatus(HttpStatus.NOT_FOUND.value());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);

    }

    /**
     * Generic exception handler
     * */
    @ExceptionHandler
    public ResponseEntity<MovieErrorResponse> handleException(Exception ex){
        MovieErrorResponse response = new MovieErrorResponse();

        response.setMessage(ex.getMessage());
        response.setStatus(HttpStatus.BAD_REQUEST.value());
        response.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}

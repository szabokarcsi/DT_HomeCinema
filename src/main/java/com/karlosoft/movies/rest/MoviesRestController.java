package com.karlosoft.movies.rest;

import com.karlosoft.movies.entity.Movie;
import com.karlosoft.movies.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/homecinema")
public class MoviesRestController {

    private MovieService movieService;

    @Autowired
    public MoviesRestController(MovieService movieService) {
        this.movieService = movieService;
    }

    // Create
    @PostMapping("/movies")
    public Movie addMovie(@RequestBody Movie movie) {
        movie.setId(0);
        return movieService.save(movie);
    }

    // Read all
    @GetMapping("/movies")
    public List<Movie> getMovies() {
        return movieService.findAll();
    }

    // Read by id
    @GetMapping("/movies/{movieId}")
    public Movie getMovieById(@PathVariable int movieId) {
        Movie foundMovie =  movieService.findById(movieId);
        if (foundMovie == null) {
            throw new RuntimeException("Movie with id " + movieId + " not found");
        }
        return foundMovie;
    }

    // Update
    @PutMapping("/movies")
    public void editMovie(@RequestBody Movie movie) {
        movieService.save(movie);
    }

    // Delete
    @DeleteMapping("/movies/{movieId}")
    public void deleteMovie(@PathVariable int movieId) {
        movieService.deleteById(movieId);
    }


    /*public Map<Integer, String> getMovies(){
        Map<Integer, String> movies = new HashMap<>();
        movies.put(1, "Triangle");
        movies.put(2, "Crime Busters");
        return movies;

    }*/


}

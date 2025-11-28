package com.karlosoft.movies.DAO;

import com.karlosoft.movies.entity.Movie;

import java.util.List;

public interface MovieDAO {

    List<Movie> findAll();
    Movie findById(int id);
    Movie save(Movie movie);
    void deleteById(int id);
}

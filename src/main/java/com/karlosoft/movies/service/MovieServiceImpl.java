package com.karlosoft.movies.service;

import com.karlosoft.movies.DAO.MovieDAO;
import com.karlosoft.movies.entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {

    private MovieDAO movieDAO;



    @Autowired
    public MovieServiceImpl(MovieDAO movieDAO) {
        this.movieDAO = movieDAO;
    }

    @Override
    public List<Movie> findAll() {
       return movieDAO.findAll();
    }

    @Override
    public Movie findById(int id) {
       return movieDAO.findById(id);
    }

    @Override
    @Transactional
    public Movie save(Movie movie) {
       return movieDAO.save(movie);
    }

    @Override
    @Transactional
    public void deleteById(int id) {
        movieDAO.deleteById(id);
    }
}

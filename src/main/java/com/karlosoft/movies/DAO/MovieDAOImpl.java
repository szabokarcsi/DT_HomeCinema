package com.karlosoft.movies.DAO;

import com.karlosoft.movies.entity.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MovieDAOImpl implements MovieDAO {

    private EntityManager em;

    @Autowired
    public MovieDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Movie> findAll() {
        //return List.of(new Movie(1, "x", 1984, "xy", 3, "desc"));
        TypedQuery<Movie> query = em.createQuery("from Movie", Movie.class);
        return query.getResultList();
    }

    @Override

    public Movie findById(int id) {
        return em.find(Movie.class, id);
    }

    @Override
    public Movie save(Movie movie) {
        Movie dbMovie = em.merge(movie);
        return dbMovie;
    }

    @Override
    public void deleteById(int id) {
        Movie movieToDelete = findById(id);
        em.remove(movieToDelete);
    }
}

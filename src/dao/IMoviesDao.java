package dao;

import model.Movies;

import java.util.ArrayList;
import java.util.List;

public interface IMoviesDao {
    void addMovie(Movies movie);
    List<Movies> listMovies();
    void updateMovies(Movies movie);
    void deleteMovie(int id);
}

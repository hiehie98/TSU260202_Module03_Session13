package dao;

import model.Movies;
import util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class MoveisImplement implements IMoviesDao{
    @Override
    public void addMovie(Movies movie) {
        Connection con = ConnectionDB.openConnection();
        try {
            CallableStatement call = con.prepareCall("{call insert_movie(?, ?, ?, ?)}");
            call.setString(1, movie.getTitle());
            call.setInt(2, movie.getReleaseYear().getValue());
            call.setString(3, movie.getDirector());
            call.setString(4, movie.getGenre());
            call.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con);
        }
    }

    @Override
    public List<Movies> listMovies() {
        Connection con = ConnectionDB.openConnection();
        List<Movies> movies = new ArrayList<>();
        try {
            CallableStatement call = con.prepareCall("{call show_movie()}");
            ResultSet rs = call.executeQuery();
            while (rs.next()) {
                Movies movie = new Movies(
                        rs.getInt("movie_id"),
                        rs.getString("title"),
                        Year.of(rs.getInt("release_year")),
                        rs.getString("director"),
                        rs.getString("genre")
                );
                movies.add(movie);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con);
        }

        return movies;
    }

    @Override
    public void updateMovies(Movies movie) {
        Connection con = ConnectionDB.openConnection();
        try {
            CallableStatement call = con.prepareCall("{call update_movie(?, ?, ?, ?, ?)}");
            call.setInt(1, movie.getId());
            call.setString(2, movie.getTitle());
            call.setInt(3, movie.getReleaseYear().getValue());
            call.setString(4, movie.getDirector());
            call.setString(5, movie.getGenre());
            call.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con);
        }

    }

    @Override
    public void deleteMovie(int id) {
        Connection con = ConnectionDB.openConnection();
        try {
            CallableStatement call = con.prepareCall("{call delete_movie(?)}");
            call.setInt(1, id);
            call.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con);
        }

    }
}

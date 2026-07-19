package model;

import java.time.Year;

public class Movies {
    private Integer id;
    private String title;
    private java.time.Year releaseYear;
    private String director;
    private String genre;

    public Movies(Integer id, String title, java.time.Year releaseYear, String director, String genre) {
        this.id = id;
        this.title = title;
        this.releaseYear = releaseYear;
        this.director = director;
        this.genre = genre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public java.time.Year getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(java.time.Year releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Movies{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", releaseYear=" + releaseYear +
                ", director='" + director + '\'' +
                ", genre='" + genre + '\'' +
                '}';
    }

    public void showProfile() {
        System.out.printf("|%2d|%4s|%-20s|%-10s|\n", id, releaseYear, director, genre);
    }
}

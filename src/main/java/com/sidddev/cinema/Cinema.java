package com.sidddev.cinema;
import java.util.Arrays;
public class Cinema {
    private final String name;
    private final Movie[] movies;
    private final Show[] shows;
    private int movieCount;
    private int showCount;
    Cinema(String name, int maxMovies, int maxShows){
        if(name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be null or blank");
        this.name = name;
        if(maxMovies <= 0) throw new IllegalArgumentException("Max movies must be positive");
        this.movies = new Movie[maxMovies];
        if(maxShows <= 0) throw new IllegalArgumentException("Max shows must be positive");
        this.shows = new Show[maxShows];
        this.movieCount = 0;
        this.showCount = 0;
    }
    public boolean addMovie(Movie movie){
        if(movie == null) return  false;
        if(movieCount == movies.length) return false;
        if(findMovie(movie.getMovieId()) != null) return false;
        movies[movieCount] = movie;
        movieCount++;
        return true;
    }

    public String getName() {
        return name;

    }

    public int getMovieCount() {
        return movieCount;
    }

    public int getShowCount() {
        return showCount;
    }

    public Movie[] getMovies() {
        return Arrays.copyOf(movies, movieCount);
    }

    public Show[] getShows() {
        return Arrays.copyOf(shows, showCount);
    }

    public Movie findMovie(int movieId){
        for(int i = 0; i<movieCount; i++){
            if(movies[i].getMovieId() == movieId) return movies[i];
        }
        return null;
    }
    public boolean addShow(Show show){
        if(show == null) return false;
        if(showCount == shows.length) return false;
        if(findShow(show.getShowId()) != null) return false;
        if(findMovie(show.getMovie().getMovieId()) == null) return false;
        shows[showCount] = show;
        showCount++;
        return true;
    }
    public Show findShow(int showId){
        for(int i = 0; i<showCount; i++){
            if(shows[i].getShowId() == showId) return shows[i];
        }
        return null;
    }
    public Show[] getShowsForMovie(int movieId){
        int matchCount = 0;
        for(int i = 0; i<showCount; i++){
            if(shows[i].getMovie().getMovieId() == movieId){
                matchCount++;
            }
        }
        Show[] result = new Show[matchCount];
        int index = 0;
        for(int i = 0; i<showCount; i++){
            if(shows[i].getMovie().getMovieId() == movieId){
                result[index] = shows[i];
                index++;
            }
        }
        return result;
    }
    public double calculateTotalRevenue(){
        double totalRevenue = 0;
        for(int i = 0; i<showCount; i++){
            totalRevenue += shows[i].calculateRevenue();
        }
        return totalRevenue;
    }
    public void displayMovies(){
        if(movieCount == 0){
            System.out.println("No movies added");
            return;
        }
        for(int i  =0 ; i<movieCount; i++){
            System.out.println(movies[i]);
        }
    }
    public void displayShows(){
        if(showCount == 0){
            System.out.println("No shows added");
            return;
        }
        for(int i = 0; i<showCount; i++){
            System.out.println(shows[i]);
        }
    }
}

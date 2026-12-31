package com.sidddev.cinema;
public class Movie {
    private final int movieId;
    private final String title;
    private final int durationMinutes;
    private final Genre genre;
    private double rating;
    Movie(int movieId, String title, int durationMinutes, Genre genre, double rating){
        if(movieId <= 0) throw new IllegalArgumentException("Invalid movie id");
        this.movieId = movieId;
        if(durationMinutes <= 0 || durationMinutes > 600)
            throw new IllegalArgumentException("Invalid duration of minutes");
        this.durationMinutes = durationMinutes;
        if(title== null || title.isBlank())
            throw new IllegalArgumentException("Invalid movie title");
        this.title = title;
        if(genre == null)
            throw new IllegalArgumentException("Invalid genre");
        this.genre = genre;
        setRating(rating);
    }
    public void setRating(double rating){
        if(rating < 0 || rating > 10 || !Double.isFinite(rating))
            throw new IllegalArgumentException("Invalid rating");
        this.rating = rating;
    }
    public int getMovieId(){
        return movieId;
    }
    public String getTitle(){
        return title;
    }
    public Genre getGenre(){
        return genre;
    }
    public double getRating(){
        return rating;
    }
    public int getDurationMinutes(){
        return durationMinutes;
    }
    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Movie)) return false;
        if(this == obj) return true;
        Movie other = (Movie) obj;
        return other.getMovieId() == movieId;
    }
    @Override
    public int hashCode(){
        return Integer.hashCode(movieId);
    }
    @Override
    public String toString(){
        return movieId+" | "+title+" | "+genre+" | "+durationMinutes+" min | "+rating+"/10";
    }
}

package com.sidddev.cinema;
import java.util.Arrays;
public class Show {
    private final int showId;
    private final Movie movie;
    private final String showTime;
    private final Seat[] seats;
    private int seatCount;
    Show(int showId, Movie movie, String showTime, int capacity){
        if(showId <= 0) throw new IllegalArgumentException("Invalid show id");
        this.showId = showId;
        if(movie== null) throw new IllegalArgumentException("Invalid movie");
        this.movie = movie;
        if(showTime == null || showTime.isBlank()) throw new IllegalArgumentException("Invalid show time");
        this.showTime = showTime;
        if(capacity <= 0) throw new IllegalArgumentException("Invalid capacity");
        this.seats = new Seat[capacity];
        this.seatCount = 0;

    }

    public int getSeatCount() {
        return seatCount;
    }

    public Seat[] getSeats() {
        return Arrays.copyOf(seats, seatCount);
    }

    public int getShowId() {
        return showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getShowTime() {
        return showTime;
    }
    public int getBookedSeatCount(){
        int bookedSeat = 0;
        for(int i = 0; i<seatCount; i++){
            if(seats[i].isBooked()) bookedSeat++;
        }
        return bookedSeat;
    }
    public int getAvailableSeatCount(){
        return seatCount - getBookedSeatCount();
    }
    public boolean addSeat(Seat seat){
        if(seat == null) return false;
        if(seats.length == seatCount) return false;
        if(findSeat(seat.getSeatNumber()) != null) return false;
        seats[seatCount] = seat;
        seatCount++;
        return true;
    }
    public Seat findSeat(String seatNumber){
        if(seatNumber == null || seatNumber.isBlank()) return null;
        for(int i = 0; i<seatCount; i++){
            if(seats[i].getSeatNumber().equals(seatNumber)) return seats[i];

        }
        return null;
    }
    public boolean bookSeat(String seatNumber){
        Seat checkSeat = findSeat(seatNumber);
        if(checkSeat == null) return false;
        return checkSeat.book();

    }
    public boolean cancelSeat(String seatNumber){
        Seat seat = findSeat(seatNumber);
        if(seat == null) return false;

        return seat.cancelBooking();

    }
    public double calculateRevenue(){
        double totalRevenue = 0;
        for(int i = 0; i<seatCount; i++){
            if(seats[i].isBooked()){
                totalRevenue += seats[i].getPrice();
            }
        }
        return totalRevenue;
    }
    public void displaySeats(){
        System.out.println("Show id: "+showId+" | Movie: "+movie.getTitle()+" | Time: "+showTime);
        if(seatCount == 0){
            System.out.println("No seats added to this show");
            return;
        }
        for(int i = 0; i<seatCount; i++){
            System.out.println(seats[i]);
        }
    }
    @Override
    public String toString(){
        return "Show Id: "+showId+" | Movie: "+movie.getTitle()+" | Time: "+showTime+" | Available Seats: "+getAvailableSeatCount()+" / "+seatCount;
    }
}

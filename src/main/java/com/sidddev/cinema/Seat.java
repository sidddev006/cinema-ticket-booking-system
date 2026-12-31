package com.sidddev.cinema;
import com.sidddev.cinema.SeatType;

public class Seat {
    private final String seatNumber;
    private final SeatType seatType;
    private boolean booked;
    Seat(String seatNumber, SeatType seatType){
        if(seatNumber == null || seatNumber.isBlank())
            throw new IllegalArgumentException("Invalid seat number");
        this.seatNumber = seatNumber;
        if(seatType == null)
            throw new IllegalArgumentException("Invalid seat type");
        this.seatType = seatType;
        this.booked = false;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public SeatType getSeatType() {
        return seatType;
    }
    public double getPrice(){
        return seatType.getPrice();
    }
    public boolean isBooked(){
        return booked;
    }
    public boolean book(){
        if(booked) return false;
        booked = true;
        return true;
    }
    public boolean cancelBooking(){
        if(!booked) return false;
        booked = false;
        return true;
    }
    @Override
    public String toString(){
        return seatNumber+" | "+seatType+" | "+getPrice()+" | "+(booked ? "BOOKED": "AVAILABLE");
    }
}

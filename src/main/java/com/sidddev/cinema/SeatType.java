package com.sidddev.cinema;

public enum SeatType {
    REGULAR(150),
    PREMIUM(250),
    RECLINER(500);
    private final double price;
    SeatType(double price){
        this.price = price;
    }
    public double getPrice(){
        return price;
    }
}

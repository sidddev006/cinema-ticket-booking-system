package com.sidddev.cinema;

import java.util.Arrays;

public class Booking {
    private final int bookingId;
    private final String customerName;
    private final Show show;
    private final Seat[] bookedSeats;
    private BookingStatus status;
    private double totalAmount;
    private final double originalAmount;
    Booking(int bookingId, String customerName, Show show, String[] seatNumbers){
        if(bookingId <= 0) throw new IllegalArgumentException("Invalid booking id");
        this.bookingId = bookingId;
        if(customerName == null || customerName.isBlank())
            throw new IllegalArgumentException("Invalid customer name");
        this.customerName = customerName;
        if(show == null) throw new IllegalArgumentException("Invalid show");
        this.show = show;
        if(seatNumbers == null || seatNumbers.length == 0) throw new IllegalArgumentException("Invalid seat numbers");
        Seat[] resolvedSeats = new Seat[seatNumbers.length];
        for(int i = 0; i< seatNumbers.length; i++){
            if(seatNumbers[i] == null || seatNumbers[i].isBlank()) throw new IllegalArgumentException("Invalid seat numbers");
            Seat seat = show.findSeat(seatNumbers[i]);
            if(seat == null ) throw new IllegalArgumentException("Invalid seat");
            if(seat.isBooked())
                throw new IllegalStateException("Seat already booked");
            for(int j = 0; j<i;j++){
                if(resolvedSeats[j] == seat)
                    throw new IllegalArgumentException("Duplicate seat not allowed");
            }
            resolvedSeats[i] = seat;
        }
        double total = 0;
        for(int i = 0; i< resolvedSeats.length; i++){
            Seat seat = resolvedSeats[i];
            seat.book();
            total += seat.getPrice();
        }
        this.bookedSeats = resolvedSeats;
        this.totalAmount = total;
        this.status = BookingStatus.PENDING;
        this.originalAmount = total;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Show getShow() {
        return show;
    }

    public Seat[] getBookedSeats() {
        return Arrays.copyOf(bookedSeats, bookedSeats.length);
    }

    public BookingStatus getStatus() {
        return status;
    }
    public double getOriginalAmount(){ return originalAmount; }

    public double getTotalAmount() {
        return totalAmount;
    }
    public boolean confirmBooking(){
        if(status != BookingStatus.PENDING) return false;
        status = BookingStatus.CONFIRMED;
        return true;
    }
    public boolean cancelBooking(){
        if(status == BookingStatus.CANCELLED) return false;
        for(int i = 0; i<bookedSeats.length; i++){
            bookedSeats[i].cancelBooking();
        }
        status = BookingStatus.CANCELLED;
        return true;
    }
    public void applyDiscount(Discount discount){
        if(status != BookingStatus.PENDING)
            throw new IllegalStateException("No discounts on confirmed or cancelled bookings");
        if(discount == null) throw new IllegalArgumentException("Discount cannot be null");
        double discountAmount = discount.apply(originalAmount);
        if(discountAmount > originalAmount || discountAmount < 0 || !Double.isFinite(discountAmount))
            throw new IllegalArgumentException("Invalid discounted amount");
        this.totalAmount = discountAmount;
    }
    @Override
    public String toString(){
        return "Booking id: "+bookingId+" | Customer name: "+customerName+" | Movie title: "+ show.getMovie().getTitle()+" | Show time: "+show.getShowTime()+" | Status: "+status+" | Original Amount: "+originalAmount+" | Total amount: "+totalAmount;
    }
}

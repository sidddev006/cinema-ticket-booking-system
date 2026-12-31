package com.sidddev.cinema;

public class Payment {
    private final int paymentId;
    private final Booking booking;
    private final double amount;
    private PaymentStatus status;
    Payment(int paymentId, Booking booking, double amount){
        if(paymentId <= 0) throw new IllegalArgumentException("Payment id must be positive");
        this.paymentId = paymentId;
        if(booking == null) throw new IllegalArgumentException("Booking cannot be null");

        if(booking.getStatus() != BookingStatus.PENDING)
            throw new IllegalStateException("Booking is already confirmed or cancelled");
        this.booking = booking;
        if(!Double.isFinite(amount) || amount < 0 || Math.abs(amount - booking.getTotalAmount()) > 0.01)
            throw new IllegalArgumentException("Invalid amount");
        this.amount = amount;
        status  = PaymentStatus.PENDING;
    }
    public int getPaymentId(){
        return paymentId;
    }
    public Booking getBooking(){
        return booking;
    }
    public double getAmount(){
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }


    public boolean processPayment(boolean paymentSucceeded){
        if(status != PaymentStatus.PENDING)
            throw new IllegalStateException("Payment can only be processed once");
        if(booking.getStatus() != BookingStatus.PENDING)
            throw new IllegalStateException("Invalid booking");
        if(paymentSucceeded){
            status = PaymentStatus.SUCCESS;
            booking.confirmBooking();
            return true;
        }
        status = PaymentStatus.FAILED;
        booking.cancelBooking();
        return false;
    }
    @Override
    public String toString(){
        return "Payment Id: "+paymentId+" | Show Booking: "+booking.getShow()+" | Amount: "+amount+" | Status: "+status;
    }
}

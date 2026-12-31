package com.sidddev.cinema;
public class FlatDiscount implements Discount{
    private final double flatAmount;
    FlatDiscount(double flatAmount){
        if(flatAmount < 0 || !Double.isFinite(flatAmount)) throw new IllegalArgumentException("Invalid amount");
        this.flatAmount = flatAmount;
    }
    @Override
    public double apply(double amount){
        if(amount < 0 || !Double.isFinite(amount))
            throw new IllegalArgumentException("Invalid amount");
        return Math.max(amount -  flatAmount, 0);
    }
}

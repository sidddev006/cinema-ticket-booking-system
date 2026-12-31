package com.sidddev.cinema;
public class PercentageDiscount implements Discount{
    private final double discountPercentage;
    PercentageDiscount(double percentage){
        if(percentage < 0 || percentage > 100 || !Double.isFinite(percentage))
            throw new IllegalArgumentException("Invalid percentage");
        this.discountPercentage = percentage;
    }
    @Override
    public double apply(double amount){
        if(amount < 0 || !Double.isFinite(amount)) throw new IllegalArgumentException("Invalid amount");
        return amount - (discountPercentage * amount) /100;
    }
}

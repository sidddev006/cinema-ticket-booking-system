package com.sidddev.cinema;
@FunctionalInterface
public interface Discount {
    double apply(double originalAmount);
}

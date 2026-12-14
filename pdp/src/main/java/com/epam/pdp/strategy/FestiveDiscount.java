package com.epam.pdp.strategy;

public class FestiveDiscount implements DiscountStrategy{

    @Override
    public double calculateDiscount(double amount)
    {
        return amount*0.25;
    }
}

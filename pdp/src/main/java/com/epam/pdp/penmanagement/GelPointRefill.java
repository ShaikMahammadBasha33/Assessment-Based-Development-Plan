package com.epam.pdp.penmanagement;

public class GelPointRefill extends Refill{

    public GelPointRefill(String colour,int capacity)
    {
        super(colour,capacity,new GelPointWritingStrategy());
    }

    @Override
    public RefillType getRefillType()
    {
        return RefillType.GEL;
    }
}

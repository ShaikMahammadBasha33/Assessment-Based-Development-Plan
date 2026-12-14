package com.epam.pdp.penmanagement;

public class MarkerRefill extends Refill{

    public MarkerRefill(String colour,int capacity)
    {
        super(colour,capacity,new MarkerWritingStrategy());
    }

    @Override
    public RefillType getRefillType()
    {
        return RefillType.MARKER;
    }
}

package com.epam.pdp.penmanagement;

public class BallPointRefill extends Refill{

    public BallPointRefill(String colour,int capacity)
    {
        super(colour,capacity,new BallPointWritingStrategy());
    }

    @Override
    public RefillType getRefillType()
    {
        return RefillType.BALLPOINT;
    }
}

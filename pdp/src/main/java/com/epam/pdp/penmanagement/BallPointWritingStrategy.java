package com.epam.pdp.penmanagement;

public class BallPointWritingStrategy implements WritingStrategy{

    @Override
    public int getInkConsumptionPerCharecter()
    {
        return 1;
    }
}

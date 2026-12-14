package com.epam.pdp.penmanagement;

public class MarkerWritingStrategy implements WritingStrategy{

    @Override
    public int getInkConsumptionPerCharecter()
    {
        return 3;
    }
}

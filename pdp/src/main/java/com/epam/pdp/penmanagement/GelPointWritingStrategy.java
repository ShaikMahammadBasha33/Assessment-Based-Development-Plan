package com.epam.pdp.penmanagement;

public class GelPointWritingStrategy implements WritingStrategy{

    @Override
    public int getInkConsumptionPerCharecter()
    {
        return 2;
    }
}

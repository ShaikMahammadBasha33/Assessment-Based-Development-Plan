package com.epam.pdp.penmanagement;

public abstract class Refill {
    private final String colour;
    private final int capacity;

    private int remainingInk;

    private final WritingStrategy writingStrategy;

    public Refill(String colour, int capacity, WritingStrategy writingStrategy)
    {
        this.colour = colour;
        this.capacity = capacity;
        this.writingStrategy = writingStrategy;
    }

    public void write(String text)
    {
        int requiredInk = text.length()*writingStrategy.getInkConsumptionPerCharecter();

        if(requiredInk>remainingInk)
        {
            throw new IllegalArgumentException("Insufficient ink to write the given text");
        }

        remainingInk-=requiredInk;
        System.out.println("Written successfully : "+text);
    }

    public int getRemainingInk()
    {
        return remainingInk;
    }

    public abstract RefillType getRefillType();
}

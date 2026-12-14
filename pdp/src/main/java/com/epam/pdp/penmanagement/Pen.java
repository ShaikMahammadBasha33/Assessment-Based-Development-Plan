package com.epam.pdp.penmanagement;

public class Pen {
    private final String brand;
    private final String model;

    private Refill refill;

    private final RefillCompatibility compatibility;

    public Pen(String brand, String model,Refill refill, RefillCompatibility compatibility)
    {
        this.brand = brand;
        this.model = model;
        this.refill =refill;
        this.compatibility = compatibility;

        replaceRefill(refill);
        
    }

    public void write(String text)
    {
        if(refill == null)
        {
            throw new IllegalArgumentException("No refill is avaiable");
        }

        refill.write(text);
    }

    public void replaceRefill(Refill newRefill){
        if(newRefill == null)
        {
            throw new IllegalArgumentException("refill can't be null");
        }

        if(!compatibility.isCompatibility(model,newRefill))
        {
            throw new IllegalArgumentException("Refill is not compatible with pen model: "+model);

        }
        this.refill = newRefill;
    }

    public String getBrand()
    {
        return brand;
    }

    public String getModel()
    {
        return model;
    }

    public Refill getRefill()
    {
        return refill;
    }


}

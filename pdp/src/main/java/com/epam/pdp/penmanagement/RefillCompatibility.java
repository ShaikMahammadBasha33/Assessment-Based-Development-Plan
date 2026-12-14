package com.epam.pdp.penmanagement;

import java.util.Locale;

public class RefillCompatibility {

    public boolean isCompatibility(String penModel, Refill refill)
    {
        if(penModel == null || penModel.isEmpty() || refill == null)
        {
            return false;
        }

        String normalizeModel = penModel.trim().toUpperCase(Locale.ROOT);

        RefillType requiredType;

        switch (normalizeModel)
        {
            case "BP_100":
            case "BP_200":
                requiredType = RefillType.BALLPOINT;
                break;

            case "GEL:100":
                requiredType = RefillType.GEL;
                break;
            case "MARKER_100":
                requiredType = RefillType.MARKER;
                break;
            default:
                return false;

        }
        return requiredType == refill.getRefillType();

    }
}

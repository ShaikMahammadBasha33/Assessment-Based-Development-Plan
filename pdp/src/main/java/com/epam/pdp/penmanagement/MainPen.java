package com.epam.pdp.penmanagement;

public class MainPen {
    public static void main(String[] args) {

        RefillCompatibility compatibility =
                new RefillCompatibility();

        Refill ballpointRefill =
                new BallPointRefill("Blue", 100);

        Pen pen = new Pen(
                "Parker",
                "BP_100",
                ballpointRefill,
                compatibility
        );

        System.out.println("Brand: " + pen.getBrand());
        System.out.println("Model: " + pen.getModel());

        pen.write("Hello");

        System.out.println(
                "Remaining ink: "
                        + pen.getRefill().getRemainingInk());

        Refill newRefill =
                new BallPointRefill("Black", 80);

        pen.replaceRefill(newRefill);

        System.out.println("\nRefill replaced successfully");

        pen.write("Java OOP Design");

        System.out.println(
                "Remaining ink: "
                        + pen.getRefill().getRemainingInk());

        try {
            Refill gelRefill =
                    new GelPointRefill("Red", 100);

            pen.replaceRefill(gelRefill);

        } catch (IllegalArgumentException exception) {
            System.out.println(
                    "Error: " + exception.getMessage());
        }

        Pen markerPen = new Pen(
                "Camlin",
                "MARKER_300",
                new MarkerRefill("Green", 100),
                compatibility
        );

        markerPen.write("JAVA");

        System.out.println(
                "Marker remaining ink: "
                        + markerPen.getRefill().getRemainingInk());
    }

}

package adc.catalog;

import adc.ratings.Ratings;

public class Catalog {
    public static String best() {
        return "Dune, " + Ratings.of("Dune");
    }
}

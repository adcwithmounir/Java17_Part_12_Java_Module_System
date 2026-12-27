package adc.app;

import adc.ratings.Ratings;

public class Main {
    public static void main(String[] args) {
        double score = Ratings.of("Dune");
        System.out.println("Dune: " + score);
        System.out.println(Ratings.class.getModule().getName());
    }
}

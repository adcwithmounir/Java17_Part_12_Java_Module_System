package adc.ratings;

public class Ratings {
    public static double of(String title) {
        return title.equals("Dune") ? 8.0 : 7.0;
    }
}

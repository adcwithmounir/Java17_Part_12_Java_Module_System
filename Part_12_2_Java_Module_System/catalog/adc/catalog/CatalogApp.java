package adc.catalog;

public class CatalogApp {
    public static void main(String[] args) {
        var movie = new Movie("Dune", 2021);
        System.out.println("Tonight: " + movie.title());
    }
}

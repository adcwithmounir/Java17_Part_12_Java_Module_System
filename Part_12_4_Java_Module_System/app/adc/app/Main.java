package adc.app;

import adc.catalog.Movie;
import adc.player.Player;

public class Main {
    public static void main(String[] args) {
        Movie movie = Player.next();
        System.out.println("Next: " + movie.title());
    }
}

package adc.catalog;

import java.sql.Date;

public class Export {
    public static void main(String[] args) {
        var release = Date.valueOf("2021-10-22");
        System.out.println("Dune, released on " + release);
    }
}

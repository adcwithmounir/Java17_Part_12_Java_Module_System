package adc.app;

import adc.catalog.Catalog;

public class Main {
    public static void main(String[] args) {
        System.out.println(Catalog.best());
        System.out.println("App: " + Main.class.getModule().getName());
        System.out.println("Catalog: " + Catalog.class.getModule().getName());
    }
}

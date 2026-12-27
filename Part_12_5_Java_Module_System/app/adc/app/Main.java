package adc.app;

import adc.reco.Recommenders;

public class Main {
    public static void main(String[] args) {
        var list = Recommenders.all();
        System.out.println(list.size() + " plugin(s)");
        list.forEach(r -> System.out.println(r.next()));
    }
}

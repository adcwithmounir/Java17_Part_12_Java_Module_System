package adc.reco;

import java.util.*;

public class Recommenders {
    public static List<Recommender> all() {
        var loader = ServiceLoader.load(Recommender.class);
        List<Recommender> found = new ArrayList<>();
        for (Recommender r : loader) found.add(r);
        return found;
    }
}

module adc.trending {
    requires adc.reco;
    provides adc.reco.Recommender with adc.trending.Trending;
}

package ma.eniad.analytics.dto;

public record ElementStatisticsDTO(
        String elementCode,
        Long pvId,
        int effectif,
        double moyenne,
        double mediane,
        double ecartTypePopulation,
        double min,
        double max,
        int nombreNotesSuperieuresOuEgalesA12) {
}

package ma.eniad.analytics.dto;

import java.util.List;

public record GradeStatisticsDTO(
        String elementCode,
        Long pvId,
        int n,
        double moyenne,
        double ecartType,
        List<Classe> histogramme,
        Diagnostic diagnostic) {

    public record Classe(int borneInf, int effectifObserve, double effectifAttendu) {}

    public record Diagnostic(
            double asymetrie,
            double aplatissement,
            double jarqueBera,
            double pValeur,
            boolean creuxCentral,
            boolean distributionAnormale) {}
}

package ma.eniad.analytics.dto;

public record SemesterStatisticsDTO(
        String anneeUniversitaire,
        String filiereCode,
        String semestreCode,
        int effectif,
        double tauxReussite,
        double moyenne) {
}

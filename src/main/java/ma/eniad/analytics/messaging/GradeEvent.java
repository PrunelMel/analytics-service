package ma.eniad.analytics.messaging;

/**
 * Evenement consomme (resultats-publies / note-modifiee).
 * TODO : champs a aligner sur contrats/evenements/*.json valides par E3.
 */
public record GradeEvent(String type, Long pvId) {
}

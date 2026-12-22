package ma.eniad.analytics.messaging;

import org.springframework.stereotype.Component;

/**
 * TODO : ajouter @KafkaListener(topics = {"resultats-publies", "note-modifiee"}) une fois
 * le schema d'evenement valide. Recalcul des agregats puis invalidation du cache.
 */
@Component
public class GradeEventConsumer {

    public void onEvent(GradeEvent event) {
        // TODO Sprint 1
    }
}

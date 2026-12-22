package ma.eniad.analytics.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Appel synchrone vers notes-service (Feign + Resilience4j).
 * Endpoint a confirmer avec E3 : GET /api/pv/{id}/deliberation
 */
@FeignClient(name = "notes-service", url = "${clients.notes.url:http://localhost:8083}")
public interface NotesServiceClient {

    @GetMapping("/api/pv/{id}/deliberation")
    String getDeliberation(@PathVariable("id") Long pvId); // TODO : remplacer String par un DTO valide avec E3
}

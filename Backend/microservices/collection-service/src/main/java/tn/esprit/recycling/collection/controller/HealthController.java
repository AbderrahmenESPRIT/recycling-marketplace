package tn.esprit.recycling.collection.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Endpoint minimal pour verifier que le service repond.
 * Les endpoints metier seront ajoutes apres validation du design (session 4).
 */
@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "service", "collection-service"
        );
    }
}

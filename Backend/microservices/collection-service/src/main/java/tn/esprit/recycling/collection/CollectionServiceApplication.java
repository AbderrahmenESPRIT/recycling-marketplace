package tn.esprit.recycling.collection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entree du microservice de gestion des collectes.
 *
 * Responsabilite : catalogue de materiaux recyclables, reservation et suivi
 * des collectes entre foyers/entreprises et collecteurs.
 *
 * NB : squelette de la phase de conception, aucune logique metier implementee.
 */
@SpringBootApplication
public class CollectionServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CollectionServiceApplication.class, args);
    }
}

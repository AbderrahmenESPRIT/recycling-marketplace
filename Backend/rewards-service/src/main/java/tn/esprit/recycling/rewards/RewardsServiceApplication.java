package tn.esprit.recycling.rewards;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entree du microservice de gestion des points de recompense.
 *
 * Responsabilite : attribuer des points aux utilisateurs pour les matieres
 * recyclees, gerer le solde et l'historique des points.
 *
 * NB : squelette de la phase de conception, aucune logique metier implementee.
 */
@SpringBootApplication
public class RewardsServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RewardsServiceApplication.class, args);
    }
}

package tn.esprit.recycling.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entree du microservice de gestion des utilisateurs.
 *
 * Responsabilite : comptes et profils des differents acteurs
 * (foyers, entreprises, collecteurs, centres de recyclage),
 * inscription et authentification.
 *
 * NB : squelette de la phase de conception, aucune logique metier implementee.
 */
@SpringBootApplication
public class UserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }
}

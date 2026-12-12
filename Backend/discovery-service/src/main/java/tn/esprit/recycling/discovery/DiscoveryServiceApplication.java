package tn.esprit.recycling.discovery;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Serveur Eureka (Service Discovery) de la Recycling Marketplace.
 *
 * Tous les microservices s'y enregistrent ; la gateway l'interroge pour
 * localiser les services sans adresses codees en dur.
 *
 * Tableau de bord : http://localhost:8761
 */
@EnableEurekaServer
@SpringBootApplication
public class DiscoveryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServiceApplication.class, args);
    }
}

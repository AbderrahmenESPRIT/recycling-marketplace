package tn.esprit.recycling.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API Gateway de la Recycling Marketplace.
 *
 * Point d'entree unique : recoit toutes les requetes clientes et les route
 * vers le bon microservice (user, collection, rewards, analytics).
 *
 * Le routage est declare dans application.yml.
 */
@SpringBootApplication
public class GatewayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}

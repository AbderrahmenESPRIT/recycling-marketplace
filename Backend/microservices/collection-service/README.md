# collection-service

Microservice **Spring Boot** (Java 17) — gestion des collectes et du catalogue de
matériaux recyclables.

- **Port :** `8081`
- **Santé :** `GET /health` ou `GET /actuator/health`

## Responsabilité
- Catalogue des matériaux recyclables (papier, verre, plastique, métal…)
- Réservation d'une collecte par un foyer / une entreprise
- Suivi du statut d'une collecte (demandée → planifiée → collectée)

## Lancer
```bash
mvn spring-boot:run
```

> Squelette de conception — la logique métier sera ajoutée après la session 4.

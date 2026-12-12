# rewards-service

Microservice **Spring Boot** (Java 17) — système de points de récompense.

- **Port :** `8082`
- **Santé :** `GET /health` ou `GET /actuator/health`

## Responsabilité
- Attribution de points lorsqu'une collecte est validée
- Solde de points par utilisateur
- Historique des gains / dépenses de points

## Lancer
```bash
mvn spring-boot:run
```

> Squelette de conception — la logique métier sera ajoutée après la session 4.

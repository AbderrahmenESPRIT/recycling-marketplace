# user-service

Microservice **Spring Boot** (Java 17) — gestion des utilisateurs.

- **Port :** `8083`
- **Santé :** `GET /health` ou `GET /actuator/health`

## Responsabilité
- Comptes et profils des acteurs : foyers, entreprises, collecteurs, centres de recyclage
- Inscription et authentification
- Rôles et droits par type d'utilisateur

## Lancer
```bash
mvn spring-boot:run
```

> Squelette de conception — la logique métier sera ajoutée après la session 4.

# gateway-service

**API Gateway** (Spring Cloud Gateway) — point d'entrée unique de la plateforme.
Toutes les requêtes clientes passent par lui, il les route vers le bon microservice.

- **Port :** `8080`
- **Santé :** `GET /actuator/health`

## Table de routage

| Chemin via la gateway | Microservice cible | Exemple |
|---|---|---|
| `/api/users/**` | user-service (`8083`) | `GET /api/users/hello` |
| `/api/collections/**` | collection-service (`8081`) | `GET /api/collections/hello` |
| `/api/rewards/**` | rewards-service (`8082`) | `GET /api/rewards/hello` |
| `/api/analytics/**` | analytics-service (`8000`) | `GET /api/analytics/hello` |

Le filtre `StripPrefix=2` retire `/api/<service>` avant de transmettre la requête
(ex. `GET /api/users/hello` → `GET /hello` sur user-service).

## Lancer
```bash
mvn spring-boot:run
```
Les URLs cibles sont configurables par variables d'environnement
(`USER_SERVICE_URI`, `COLLECTION_SERVICE_URI`, `REWARDS_SERVICE_URI`,
`ANALYTICS_SERVICE_URI`) — utilisées par `docker-compose` pour pointer sur les
noms de conteneurs.

> Un **Service Discovery** (Eureka) pourra remplacer ces URLs statiques plus tard.

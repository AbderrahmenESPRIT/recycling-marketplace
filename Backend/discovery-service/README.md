# discovery-service

**Service Discovery** (Eureka Server) — annuaire central des microservices.

- **Port :** `8761`
- **Tableau de bord :** http://localhost:8761
- **Santé :** `GET /actuator/health`

## Rôle
Chaque microservice (user, collection, rewards, gateway) s'enregistre ici au
démarrage. La **gateway** interroge Eureka pour localiser les services via
`lb://<nom-service>`, sans adresses IP codées en dur.

## Lancer
```bash
mvn spring-boot:run
```
À lancer **en premier**, avant les autres services.

> Le service Python `analytics-service` n'est pas un client Eureka : la gateway
> le route de façon statique (voir `gateway-service`).

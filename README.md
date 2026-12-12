# Recycling Marketplace — Tunisie ♻️

> Projet final — **ESPRIT · Applications Web Distribuées (MT-41) · 2026–2027**
> Thème imposé : **protection de l'environnement en Tunisie**

Plateforme qui relie les **foyers (households)** et **entreprises (businesses)** aux
**collecteurs (collectors)** et **centres de recyclage (recycling companies)**, avec
réservation de collectes, catalogue de matériaux recyclables et un système de
**points de récompense (reward points)**.

---

## 1. Problème environnemental traité

La Tunisie produit environ **2,6 millions de tonnes de déchets ménagers par an**
(≈ 365 kg/personne), dont seulement **4 à 7 % sont recyclés** et **~85 % enfouis**.
_Source : AFP via Jordan Times, déc. 2021._

**Notre réponse :** une marketplace qui organise la collecte sélective à la source,
valorise le geste de tri par des points de récompense, et fournit aux centres de
recyclage des données exploitables.

## 2. Utilisateurs

| Acteur | Ce que l'application lui apporte |
|---|---|
| **Foyers / Entreprises** | Réserver une collecte, suivre leurs matériaux, gagner des points |
| **Collecteurs** | Recevoir et planifier les demandes de collecte |
| **Centres de recyclage** | Recevoir les flux de matériaux et consulter les statistiques |

## 3. Architecture microservices

Backend découpé en services métier indépendants, chacun avec ses propres données,
conformément aux exigences du cours (gateway, discovery, configuration, sécurité,
communication inter-services, conteneurs).

```
                        ┌──────────────┐
      Frontend  ─────▶  │  API Gateway │  (à ajouter)
                        └──────┬───────┘
                               │
   ┌───────────────┬──────┴───────┬──────────────────┐
   ▼               ▼              ▼                  ▼
┌──────────┐ ┌───────────────┐ ┌───────────┐ ┌──────────────────┐
│ user-    │ │ collection-   │ │ rewards-  │ │ analytics-       │
│ service  │ │ service       │ │ service   │ │ service (Python) │
│ (Spring) │ │ (Spring Boot) │ │ (Spring)  │ │ service avancé   │
└──────────┘ └───────────────┘ └───────────┘ └──────────────────┘
  comptes &     collectes &      points de      statistiques &
  profils       catalogue        récompense      calculs
```

> **3 microservices Spring Boot** (Java) + **1 microservice Python** (FastAPI).

### Responsabilités des services

| Service | Stack | Port | Responsabilité |
|---|---|---|---|
| **user-service** | Spring Boot (Java 17) | `8083` | Comptes et profils (foyers, entreprises, collecteurs, centres), auth |
| **collection-service** | Spring Boot (Java 17) | `8081` | Catalogue de matériaux, réservation et suivi des collectes |
| **rewards-service** | Spring Boot (Java 17) | `8082` | Attribution et solde des points de récompense |
| **analytics-service** | Python (FastAPI) | `8000` | **Service avancé** : statistiques, calculs, indicateurs de recyclage |

> ℹ️ Les composants d'infrastructure (**API Gateway**, **Service Discovery**,
> **Config Server**, **sécurité**) seront ajoutés après l'approbation du design en
> session 4. Cette version contient uniquement les **squelettes des 4 services métier**.

## 4. Technologies choisies

- **Backend :** 3 microservices Spring Boot 3 (Java 17, Maven) + 1 service FastAPI (Python 3.12)
- **Frontend :** à confirmer (Angular / React) — voir `Frontend/`
- **Communication :** REST (évolution possible vers messaging asynchrone)
- **Conteneurisation :** Docker / Docker Compose
- **Gestion de version :** Git

## 5. Structure du dépôt

```
recycling-marketplace/
├── Backend/
│   ├── user-service/            # Spring Boot — comptes & profils
│   ├── collection-service/      # Spring Boot — collectes & catalogue
│   ├── rewards-service/         # Spring Boot — points de récompense
│   ├── analytics-service/       # Python FastAPI — service avancé
│   └── docker-compose.yml       # orchestration locale des 4 services
├── Frontend/                    # application cliente (à définir)
├── Documentation/
│   ├── Presentation/            # support de la session 4
│   └── Diagrams/                # diagrammes d'architecture
└── README.md
```

## 6. Démarrer en local

### Tout lancer avec Docker Compose
```bash
cd Backend
docker compose up --build
```

### Lancer un service individuellement
```bash
# Services Spring Boot
cd Backend/user-service       && mvn spring-boot:run
cd Backend/collection-service && mvn spring-boot:run
cd Backend/rewards-service    && mvn spring-boot:run

# Service analytique Python
cd Backend/analytics-service
python -m venv .venv && . .venv/Scripts/activate   # Windows PowerShell
pip install -r requirements.txt
uvicorn app.main:app --reload
```

Chaque service expose un endpoint de santé `GET /health` (ou `/actuator/health`
pour les services Spring Boot).

## 7. Répartition des tâches (à compléter)

| Membre | Rôle / Service |
|---|---|
| _…_ | collection-service |
| _…_ | rewards-service |
| _…_ | analytics-service |
| _…_ | Frontend |
| _…_ | Infrastructure (gateway, discovery, config) |

## 8. État du projet

🟡 **Phase de conception (pré-session 4).** Squelettes des microservices en place,
prêts à être validés. Aucune logique métier finale n'est encore implémentée.

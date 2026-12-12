"""
Service analytique (service avance) de la Recycling Marketplace.

Responsabilite : calculs et statistiques sur les collectes et le recyclage
(volumes par materiau, taux de recyclage, classements, indicateurs).

NB : squelette de la phase de conception, aucune logique metier implementee.
"""
from fastapi import FastAPI

app = FastAPI(
    title="Recycling Marketplace - Analytics Service",
    description="Service avance : statistiques et calculs de recyclage",
    version="0.1.0",
)


@app.get("/health")
def health():
    """Verifie que le service repond."""
    return {"status": "UP", "service": "analytics-service"}


@app.get("/hello")
def hello():
    """Endpoint de demonstration : renvoie un message avec le nom du service."""
    return "Hello from analytics-service"

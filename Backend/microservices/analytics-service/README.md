# analytics-service

Microservice **Python (FastAPI)** — **service avancé** exigé par les consignes.

- **Port :** `8000`
- **Santé :** `GET /health`
- **Docs interactives :** `GET /docs` (Swagger UI fourni par FastAPI)

## Responsabilité
- Calcul des volumes recyclés par matériau et par région
- Taux de recyclage et évolution dans le temps
- Indicateurs et classements (foyers / collecteurs les plus actifs)

## Lancer
```bash
python -m venv .venv
. .venv/Scripts/activate       # Windows PowerShell
pip install -r requirements.txt
uvicorn app.main:app --reload
```

> Squelette de conception — la logique métier sera ajoutée après la session 4.

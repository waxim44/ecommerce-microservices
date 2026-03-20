# E-Commerce Microservices — TD N°1

## Architecture

```
                    ┌─────────────────┐
                    │  Gateway :8084  │
                    └────────┬────────┘
           ┌─────────────────┼─────────────────┐
           │                 │                 │
    ┌──────▼──────┐  ┌──────▼──────┐  ┌──────▼──────┐
    │  Catalogue  │  │  Commande   │  │  Paiement   │
    │    :8081    │  │    :8082    │  │    :8083    │
    └──────┬──────┘  └──────┬──────┘  └──────┬──────┘
           │                │                 │
    ┌──────▼──────┐  ┌──────▼──────┐  ┌──────▼──────┐
    │ PostgreSQL  │  │ PostgreSQL  │  │ PostgreSQL  │
    │ catalogue_db│  │ commande_db │  │ paiement_db │
    └─────────────┘  └─────────────┘  └─────────────┘

    ┌─────────────┐  ┌─────────────┐
    │   Eureka    │  │   Config    │
    │    :8761    │  │    :8888    │
    └─────────────┘  └─────────────┘
```

## Prérequis

- JDK 17+
- Maven 3.9+
- Docker Desktop

## Build & Run

### 1. Compiler tous les services

```bash
for svc in discovery-service config-service catalogue-service commande-service paiement-service gateway-service; do
  echo "Building $svc..."
  cd $svc && mvn clean package -DskipTests && cd ..
done
```

### 2. Construire les images Docker

```bash
for svc in discovery-service config-service catalogue-service commande-service paiement-service gateway-service; do
  docker build -t $svc:1.0 ./$svc
done
```

### 3. Lancer avec Docker Compose

```bash
docker compose up -d
```

### 4. Vérifier

- Eureka : http://localhost:8761
- Config : http://localhost:8888
- Gateway : http://localhost:8084
- Catalogue : http://localhost:8081/api/v1/produits
- Commande : http://localhost:8082/api/v1/commandes
- Paiement : http://localhost:8083/api/v1/paiements

### 5. Tester les endpoints

```bash
# Créer un produit
curl -X POST http://localhost:8081/api/v1/produits \
  -H "Content-Type: application/json" \
  -d '{"nom":"Laptop","prix":999.99,"description":"PC portable","stock":10}'

# Lister les produits
curl http://localhost:8081/api/v1/produits

# Créer une commande (appel Feign vers catalogue)
curl -X POST http://localhost:8082/api/v1/commandes \
  -H "Content-Type: application/json" \
  -d '{"clientNom":"Ahmed","clientEmail":"ahmed@test.com","lignes":[{"produitId":1,"quantite":2}]}'

# Créer un paiement
curl -X POST http://localhost:8083/api/v1/paiements \
  -H "Content-Type: application/json" \
  -d '{"commandeId":1,"montant":1999.98,"modePaiement":"CARTE"}'

# Tester via Gateway
curl http://localhost:8084/api/v1/produits
```

### 6. Arrêter

```bash
docker compose down       # Garder les données
docker compose down -v    # Supprimer les volumes
```

### Mode développement (build auto)

Décommenter les lignes `build:` dans `docker-compose.yml` et commenter `image:` :

```bash
docker compose up --build -d
```

## Communication inter-services

- **commande-service → catalogue-service** : via OpenFeign (client déclaratif)
- **Découverte** : Eureka (tous les services s'enregistrent)
- **Configuration** : Config Server (profil natif, fichiers locaux)
- **Routage** : Spring Cloud Gateway (routes basées sur les paths)

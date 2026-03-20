#!/bin/bash
set -e
echo "=== Building all microservices ==="

for svc in discovery-service config-service catalogue-service commande-service paiement-service gateway-service; do
  echo ""
  echo ">>> Building $svc..."
  cd $svc
  mvn clean package -DskipTests
  cd ..
done

echo ""
echo "=== Building Docker images ==="
for svc in discovery-service config-service catalogue-service commande-service paiement-service gateway-service; do
  echo ">>> Docker build $svc..."
  docker build -t $svc:1.0 ./$svc
done

echo ""
echo "=== All done! Run: docker compose up -d ==="

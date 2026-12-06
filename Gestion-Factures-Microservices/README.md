# Gestion de factures — Architecture microservices

Projet académique de gestion de factures, clients et produits, construit avec Spring Boot et Spring Cloud.

## Architecture

| Composant | Rôle | Port |
|---|---|---:|
| discovery-service | Registre Eureka | 8761 |
| config-service | Configuration centralisée (native) | 8888 |
| gateway-service | Point d'entrée et routage | 8080 |
| customer-service | Gestion des clients | 8081 |
| inventory-service | Gestion des produits | 8082 |
| billing-service | Gestion des factures + OpenFeign | 8083 |
| frontend-angular | Interface web | 4200 |

## Prérequis

- JDK 21
- Maven 3.9+
- Node.js 20+ et npm (pour Angular)

## Lancement sous Windows / PowerShell

Depuis la racine du projet, ouvrir un terminal distinct par service et exécuter :

```powershell
mvn -pl discovery-service spring-boot:run
mvn -pl config-service spring-boot:run
mvn -pl customer-service spring-boot:run
mvn -pl inventory-service spring-boot:run
mvn -pl billing-service spring-boot:run
mvn -pl gateway-service spring-boot:run
```

Démarrer dans cet ordre : Eureka, Config Server, services métier, puis Gateway.
Le Config Server utilise le dossier `config-repo` en mode natif. Les services déclarent `optional:configserver:` pour rester démarrables même si le serveur de configuration n'est pas disponible.

Pour lancer Angular :
```powershell
cd frontend-angular
npm install
npm start
```

## API (via Gateway)

- `GET http://localhost:8080/customers`
- `POST http://localhost:8080/customers`
- `GET http://localhost:8080/products`
- `POST http://localhost:8080/products`
- `GET http://localhost:8080/bills`
- `GET http://localhost:8080/bills/{id}`
- `POST http://localhost:8080/bills` — exemple ci-dessous

```json
{
  "customerId": 1,
  "productItems": [
    { "productId": 1, "quantity": 2 },
    { "productId": 2, "quantity": 1 }
  ]
}
```

## Données de démonstration

Créer d'abord un client et des produits via les endpoints POST. Les bases H2 sont en mémoire : les données sont réinitialisées au redémarrage.

Console H2 : `/h2-console` sur les ports 8081, 8082 et 8083 (JDBC URL `jdbc:h2:mem:<service>Db`, user `sa`, mot de passe vide).

## Référence pédagogique

Structure inspirée du dépôt public de Mohamed Youssfi :
https://github.com/mohamedYoussfi/micro-services-app

Ce projet est une implémentation dédiée au sujet « Gestion de factures ». Les versions retenues sont Spring Boot 3.3.5, Spring Cloud 2023.0.3 et Java 21.

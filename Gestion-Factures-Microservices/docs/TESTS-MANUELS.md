# Vérifications manuelles

1. Ouvrir Eureka : http://localhost:8761
2. Vérifier les états de santé : `http://localhost:8081/actuator/health`, `8082/actuator/health`, `8083/actuator/health`
3. Créer un client :

```http
POST http://localhost:8080/customers
Content-Type: application/json

{"name":"Client Démo","email":"demo@example.com"}
```

4. Créer deux produits :

```http
POST http://localhost:8080/products
Content-Type: application/json

{"name":"Clavier","price":250,"quantity":10}
```

5. Créer une facture (remplacer les identifiants par ceux retournés) :

```http
POST http://localhost:8080/bills
Content-Type: application/json

{"customerId":1,"productItems":[{"productId":1,"quantity":2}]}
```

6. Consulter `GET http://localhost:8080/bills` et vérifier le total.
7. Lancer Angular sur http://localhost:4200.

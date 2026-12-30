# Gestion de projet : microservice Livrable

| Service | Ports | Base |
| --- | --- | --- |
| livrable-service | REST 8081, gRPC 9090 | livrables_v2 |
| tache-service (simplifié) | REST 8082 | taches |

Prérequis : JDK 17+, Maven, Docker, MySQL de XAMPP démarré.

    docker compose up -d
    cd livrable-service && mvn spring-boot:run      # terminal 1
    cd tache-service    && mvn spring-boot:run      # terminal 2

Tests (sans MySQL ni Docker) : `cd livrable-service && mvn test`

## Démonstration (Postman)
1. POST http://localhost:8082/taches
   `{"projetId":1,"nom":"Appli mobile","nature":"DEVELOPPEMENT","versionnable":true}`
2. GET http://localhost:8082/taches/1/livrable?protocole=rest  puis  ?protocole=grpc
3. PATCH http://localhost:8081/livrables/1/terminer  -> refusé (409), champs manquants
4. PUT http://localhost:8081/livrables/1/details
   `{"technologie":"Spring Boot","urlDepot":"https://github.com/..."}`
5. POST http://localhost:8081/livrables/1/versions  `{"numero":"1.0","description":"première version"}`
6. PATCH http://localhost:8081/livrables/1/terminer
7. GET http://localhost:8082/taches  -> la tâche est terminée (retour par Kafka)

Budget : `{"montant":15000,"devise":"TND"}` — Document : `{"format":"PDF","urlFichier":"..."}`

Les identifiants 1 supposent des bases vides.

## gRPC direct
Postman > New > gRPC, adresse localhost:9090, importer
`livrable-service/src/main/proto/livrable.proto`.

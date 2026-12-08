# Architecture microservices – Docker Compose

| Composant | Port | Rôle |
|---|---|---|
| eureka-server | 8761 | Découverte de services |
| ms-student-1 / ms-student-2 | 8081 / 8082 | Même image, 2 instances |
| ms-reservation | 8083 | Appelle ms-student-service via OpenFeign |
| gateway | 9000 | Point d'entrée, routage dynamique (Discovery Locator) |

## Lancement (une seule commande)

    docker compose up --build

## Démonstration (PowerShell)

1. Enregistrement dans Eureka : http://localhost:8761
   (MS-STUDENT-SERVICE x2, MS-RESERVATION-SERVICE, GATEWAY)

2. Appel Reservation -> Student via OpenFeign :

       curl.exe -X POST "http://localhost:8083/reservations?studentId=1&yearUniv=2026-2027&startDate=2026-10-10&endDate=2026-10-20"

   Étudiant inexistant (doit renvoyer 404) :

       curl.exe -i -X POST "http://localhost:8083/reservations?studentId=99&yearUniv=2026-2027&startDate=2026-10-10&endDate=2026-10-20"

3. Accès par la Gateway :

       curl.exe http://localhost:9000/ms-student-service/student
       curl.exe http://localhost:9000/ms-reservation-service/reservations

4. Répartition entre les instances (le port alterne 8081 / 8082) :

       1..6 | ForEach-Object { curl.exe -s http://localhost:9000/ms-student-service/api/instance; "" }
       1..6 | ForEach-Object { curl.exe -s http://localhost:9000/ms-reservation-service/reservations/instance-test; "" }

5. Routes de la Gateway : http://localhost:9000/actuator/gateway/routes

## Arrêt

    docker compose down

## Remarques

- Les URL entre conteneurs utilisent le nom du conteneur (`eureka-server`), jamais `localhost`.
  L'URL Eureka est surchargée par la variable d'environnement
  `EUREKA_CLIENT_SERVICEURL_DEFAULTZONE` ; les `application.properties` gardent `localhost`
  pour pouvoir toujours lancer les services depuis IntelliJ.
- Chaque instance Student a sa propre base H2 en mémoire : les données ne sont pas partagées
  (les 3 étudiants de démonstration sont recréés au démarrage de chaque instance).

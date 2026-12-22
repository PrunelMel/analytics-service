# analytics-service

Statistiques, loi normale, prediction et alertes (port 8086). Fonctionnalites : F5, F6, F7 (puis F2, F3, F9 a F11).

## Prerequis
- Java 21, Maven (ou `mvnw`), Docker (PostgreSQL via `docker compose up -d` a la racine du monorepo)

## Lancer
```bash
./mvnw spring-boot:run
curl http://localhost:8086/actuator/health
```

## Tests
```bash
./mvnw test
```

## Conventions
Voir `docs/architecture/`. Commits : `type(analytics): description (US-xx)`.

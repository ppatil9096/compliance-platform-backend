# India SME Manufacturing Compliance Platform (Local-first)

## What you get (backend MVP)
- Spring Boot 4.0.2 + Java 25 baseline
- H2 (file mode) + Flyway migrations
- Modular packages (iam, catalog, tracker, documents, reminders, audit)
- JWT login endpoint issuing access token (HMAC)
- Compliance templates CRUD (catalog)
- Compliance item CRUD (tracker) with status workflow
- Document upload/download abstraction (local filesystem store)
- In-app reminders table + scheduled job skeleton
- Audit events on key actions

## Run locally

```bash
cd backend
mvn spring-boot:run
```

H2 console: http://localhost:8080/h2

## API quickstart

1) Login (demo users are created on startup):

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"username":"admin","password":"admin"}'
```

2) Use the returned token:

```bash
TOKEN=... 
curl http://localhost:8080/api/catalog/compliance-types \
  -H "Authorization: Bearer $TOKEN"
```

## Next
- Add Angular 21 UI (we’ll generate next)
- Add reminder delivery integrations (email/SMS/WhatsApp)
- Dockerize (Postgres + MinIO)
- Microservices split + GCP deployment

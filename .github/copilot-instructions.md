# Copilot Instructions

Monorepo: Spring Boot backend (`backend/`) + Next.js frontend (`frontend/`) for carrier dock appointment scheduling. No external services (no Docker, no external DB).

## Build, test, lint

Backend (`backend/`, Java 21, Gradle Kotlin DSL):
- All tests: `./gradlew test`
- Single class / method: `./gradlew test --tests "com.rbglobal.dockscheduling.service.AppointmentServiceTest"` / `--tests "*AppointmentServiceTest.methodName"`
- Run server (port 8080): `./gradlew bootRun`
- Swagger UI: `http://localhost:8080/swagger-ui.html`; OpenAPI JSON: `http://localhost:8080/v3/api-docs` (springdoc)
- H2 console: `http://localhost:8080/h2-console` (`jdbc:h2:mem:dockdb`, user `sa`, empty password)

Frontend (`frontend/`, Node >= 22.12):
- Install: `npm install`; dev server (port 3000): `npm run dev`
- Tests (Vitest, single run): `npm test`; single file: `npx vitest run src/__tests__/page.test.tsx`; by name: `npx vitest run -t "name"`
- Lint: `npm run lint`; production build check: `npm run build`

Run both `./gradlew test` and `npm test` after changes.

## Architecture

- Backend layers under `com.rbglobal.dockscheduling`: `controller` → `service` → `repository` (Spring Data JPA), with `domain` (JPA entities/enums), `dto` (response records mapped via `XxxResponse.from(entity)`), and `config` (`CorsConfig`, `DataSeeder`).
- H2 in-memory with `ddl-auto=create-drop`; `DataSeeder` seeds 4 docks and 6 appointments on every startup. Dock types / trailer types: `DRY_VAN`, `REEFER`; appointment status: `SCHEDULED`, `CANCELLED`.
- REST under `/api/**` on `:8080`; CORS origin comes from `app.cors.allowed-origin` (`http://localhost:3000`).
- Frontend (App Router) talks to the backend via `src/lib/appointments.ts`, which holds the shared types, carrier list, and fetch helpers. Base URL is `NEXT_PUBLIC_API_URL` (default `http://localhost:8080`; see `.env.local.example`).

## Conventions

- **Lombok (backend):** entities use `@Getter @Setter @NoArgsConstructor`; services/controllers/`DataSeeder` use `@RequiredArgsConstructor` for constructor injection. DTOs stay as Java records.

- **Simulated auth:** no login. The top-bar carrier switcher selects a `carrierId` (`carrier-alpha`, `carrier-beta`, `carrier-gamma`) that is sent to the API as a request parameter/header. The backend `GET /api/appointments` takes optional `date` (ISO `yyyy-MM-dd`) and `carrierId` params.
- **Payload parity:** frontend TypeScript types in `src/lib/appointments.ts` mirror backend DTO JSON (`AppointmentResponse`, `DockResponse`); update both sides together.
- Follow existing package/component structure; keep changes small and avoid new external dependencies.
- **Next.js version differs from common training data** (Next 16, React 19, Tailwind 4): read the relevant guide in `frontend/node_modules/next/dist/docs/` before writing Next.js code, and heed deprecation notices (see `frontend/AGENTS.md`).
- Backend tests: unit tests per service (`AppointmentServiceTest`, `DockServiceTest`) and an integration test (`AppointmentIntegrationTest`); frontend tests live in `src/__tests__/`.

# CareerFit

CareerFit compares a CV with a job posting and shows which requirements the CV supports. Each assessment includes a quote from the posting, evidence from the CV when available, and a short explanation. Users can review suggestions, reopen saved reports, and delete analyses.

The interface and generated explanations are in Polish.

## How scoring works

Gemini extracts requirements and classifies the evidence. Java checks whether the quoted text occurs in the original documents, then calculates a weighted coverage score. Required skills carry two points each. Optional skills carry one.

| Requirement | Evidence in the CV | Status | Points |
|---|---|---|---:|
| Java, required | Built a Java application | `MATCHED` | 2/2 |
| Spring Boot, required | Used Spring Boot in the same project | `MATCHED` | 2/2 |
| SQL, required | Mentions PostgreSQL but gives no example of writing SQL | `UNCERTAIN` | 0/2 |
| Docker, optional | No mention | `NOT_FOUND` | 0/1 |
| Angular, optional | No mention | `NOT_FOUND` | 0/1 |

This example gives **4 out of 8 points, or 50% coverage**. Only confirmed matches earn points. The calculator rounds to the nearest whole percent and returns no score (`null` in JSON) if the posting contains no identifiable requirements.

The score measures evidence in the CV. A missing reference does not establish that the candidate lacks a skill. Quote validation checks the text itself, but the model can still misinterpret a quote or miss a requirement.

## Architecture

- **Backend** — Java 21, Spring Boot 4.2, Spring AI 2.1, Spring Data JPA and Hibernate.
- **Frontend** — Angular 22, TypeScript and RxJS.
- **Storage** — PostgreSQL with Flyway migrations. Each analysis stores the original documents and a JSONB report.

`AnalysisWorkFlowService` calls Gemini through `AiService` before opening the database transaction. Once validation and scoring succeed, `AnalysisService` saves both documents and the report in one transaction. If generation fails, no partial record is saved.

The Angular client receives the new ID and fetches the saved report. Reopening a report from history reads PostgreSQL without calling Gemini again.

## Run locally

Use JDK 21, PostgreSQL, Node.js 26 with npm, and a [Gemini API key](https://aistudio.google.com/apikey). The repository includes the Maven Wrapper. The commands below use PowerShell and start from the repository root.

### 1. Create the database

Connect to PostgreSQL as `postgres` and run this once in pgAdmin or psql.

```sql
CREATE DATABASE careerfit;
```

The backend expects PostgreSQL at `localhost:5432` with username `postgres`. Adjust the datasource settings in `backend/src/main/resources/application.properties` if needed. Flyway applies migrations on startup, then Hibernate validates the schema.

### 2. Start the backend

Set the following environment variables in the terminal that runs the backend or in the IntelliJ run configuration for `CareerfitApplication`. Keep actual credentials out of Git.

| Variable | Value |
|---|---|
| `DB_PASSWORD` | Password for the PostgreSQL user |
| `GEMINI_API_KEY` | Key with access to the configured Gemini model |

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

Open [the health endpoint](http://localhost:8080/api/health) to check that the API responds. This endpoint does not call Gemini.

### 3. Start the frontend

Open a second terminal at the repository root.

```powershell
cd frontend
npm ci
npm start
```

Open [CareerFit](http://localhost:4200). The Angular development server forwards `/api` requests to Spring Boot on port 8080.

## REST API

| Method | Path | Successful response |
|---|---|---|
| GET | `/api/health` | 200 — API status |
| POST | `/api/analysis` | 201 — ID and creation time |
| GET | `/api/analysis?page=0&size=10` | 200 — paginated history, newest first |
| GET | `/api/analysis/{id}` | 200 — original documents and saved report |
| DELETE | `/api/analysis/{id}` | 204 — analysis deleted |

Example request body for `POST /api/analysis`

```json
{
  "cvText": "Stworzyłem aplikację w Javie i Spring Boot. Dane zapisuję w PostgreSQL.",
  "jobOfferText": "Wymagamy znajomości Javy, Spring Boot i SQL. Mile widziany Docker."
}
```

Both fields must contain non-whitespace text and accept up to 30,000 characters each. Page numbers start at zero. Page size must be between 1 and 100. Invalid input returns `400`. Looking up or deleting an unknown UUID returns `404`.

## Backend unit tests

Run the calculator, validator and service tests from `backend` without starting PostgreSQL or calling Gemini.

```powershell
.\mvnw.cmd "-Dtest=MatchScoreCalculatorTest,AiResultValidatorTest,AnalysisServiceTest" test
```

## Privacy and scope

This project is a local demo. The backend sends both documents to Gemini and stores them in PostgreSQL. There is no authentication or per-user history. Anyone with API access can read and delete saved analyses. Use fictional documents for demonstrations.

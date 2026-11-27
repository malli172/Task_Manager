# Plain Java AI Task Manager

A dependency-free Java 17 task manager that exposes REST-style operations as Java methods. It supports immutable tasks, CRUD, validation, AI-assisted natural-language task creation, subtasks, safe retries, filtering/sorting/pagination, and observer events. It does not start an HTTP server and does not use Spring Boot.

## Requirements
- JDK 17+
- IntelliJ IDEA, Cursor, or another Java IDE
- Git (optional, for GitHub submission)
- An LLM API key only if you connect a real `LlmClient`; offline mode needs no key or internet.

## Package structure
`model` contains Task, TaskRequest, ParsedTask, TaskQuery, and Priority. `repository` contains the repository interface and singleton in-memory implementation. `service` contains business logic, filters/sorts contracts, and idempotency storage. `parser` contains parser and breakdown strategies, factories, JSON helper, and fake/faulty clients. `event` contains observer listeners. `exception` contains the API exception hierarchy. `api` contains TaskApi, ApiResponse, JSON serialization, and error factory. `app` contains Main and TestRunner.

## Compile and run
From the project root:

```bash
javac -d out $(find src/main/java -name '*.java')
java -cp out app.Main
java -cp out app.TestRunner
```

Windows PowerShell alternative:

```powershell
Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName } | Set-Content sources.txt
javac -d out @sources.txt
java -cp out app.Main
java -cp out app.TestRunner
```

## LLM configuration
Set `LLM_API_KEY` in your environment; never commit it. The `ParserFactory` selects an LLM parser when a key is present and a rule-based parser otherwise. This repository intentionally provides the `LlmClient` interface as the integration seam: supply an HTTP implementation for your chosen provider. `FakeLlmClient` and `FaultyLlmClient` allow deterministic offline tests. `Main` defaults to the rule-based parser so it works without credentials.

Linux/macOS: `export LLM_API_KEY='your-key'`  
PowerShell: `$env:LLM_API_KEY='your-key'`

## TaskParser extension contract
Implement `parser.TaskParser` and its `ParsedTask parse(String text, String today)` method. The `today` argument is ISO-8601 (`YYYY-MM-DD`) and must be used to resolve relative dates. Return title, description, dueDate (ISO date or null), and recurrence. Do not trust parser output: TaskService validates it before saving. Plug a new implementation into TaskService or ParserFactory without changing business logic.

## API operations
All methods return `ApiResponse`, which contains an integer status code and a JSON-style body.

| Operation | Parameters | Success | Error statuses |
|---|---|---:|---|
| createTask | TaskRequest, optional idempotencyKey | 201 | 400, 422, 500 |
| getTask | id | 200 | 404, 500 |
| getAllTasks | none | 200 | 500 |
| updateTask | id, TaskRequest | 200 | 400, 404, 500 |
| deleteTask | id | 200 | 404, 500 |
| createTaskFromText | text, optional idempotencyKey | 201 | 400, 422, 502, 503, 500 |
| createSubtask | parentId, TaskRequest | 201 | 400, 404, 500 |
| listSubtasks | parentId | 200 | 404, 500 |
| breakDownTask | id, optional idempotencyKey | 201 | 400, 404, 422, 502, 500 |
| searchTasks | TaskQuery | 200 | 400, 500 |

### Example calls and responses

```java
api.createTask(new TaskRequest("Pay rent", "Monthly rent", "false", "2026-12-01", "HIGH"), "rent-1");
// HTTP 201 {"id":1,"parentId":null,"title":"Pay rent", ...}
api.getTask(1);
// HTTP 200 {"id":1,"title":"Pay rent", ...}
api.getAllTasks();
// HTTP 200 {"tasks":[...]}
api.updateTask(1, new TaskRequest("Pay rent", "Pay landlord", "true", "2026-12-01", "HIGH"));
// HTTP 200 {"id":1,"completed":true, ...}
api.createSubtask(1, new TaskRequest("Transfer money", "Use banking app", "false", null, "MEDIUM"));
// HTTP 201 {"id":2,"parentId":1, ...}
api.listSubtasks(1);
// HTTP 200 {"tasks":[...]}
api.breakDownTask(1, "break-1");
// HTTP 201 {"tasks":[...]}
api.createTaskFromText("Remind me to pay rent tomorrow", "nlp-1");
// HTTP 201 {"id":3,"title":"Pay rent", ...}
api.searchTasks(TaskQuery.builder().search("rent").page(1).pageSize(10).sortBy("title").build());
// HTTP 200 {"tasks":[...]}
api.deleteTask(1);
// HTTP 200 {"deleted":true}
api.createTask(new TaskRequest(" ", "desc", "false", null, "LOW"), null);
// HTTP 400 {"error":{"code":"VALIDATION_ERROR","message":"Validation failed","details":[{"field":"title","issue":"must not be empty"}]}}
```

## Design patterns
- Builder: `Task.Builder`, `TaskQuery.Builder`.
- Singleton: `InMemoryTaskRepository`, `IdempotencyStore`.
- Factory: `ParserFactory`.
- Strategy: `TaskParser`, `BreakdownStrategy`, `SortStrategy`, and `TaskFilter` interfaces.
- Observer: `TaskEventListener`, `ConsoleLogListener`, `AuditTrailListener`.
- Dependency Inversion: TaskService depends on `TaskRepository`, `TaskParser`, and `BreakdownStrategy` interfaces.

## Prompts
Task creation prompt: "Today is {today}. Convert this request into JSON only with string fields title, description, dueDate (YYYY-MM-DD or null), recurrence (or null). Do not invent details. Request: {text}". Including today's date grounds relative-date resolution; strict JSON makes parsing predictable; explicit nulls avoid ambiguous missing values.

Breakdown prompt: "Break this task into 2-6 actionable subtasks. Return one per line as title|description only. Task: {title}. {description}". A fixed delimiter makes the response easy to parse and validate.

## AI-generated test critique and hardening
The test runner covers blank input, impossible dates, unknown IDs, idempotency key reuse and conflict, invalid LLM output, no-save-on-invalid-output, pagination/filter execution, subtask nesting rejection, and cascading parent deletion. Tests use fake clients and do not need credentials. In a production version, add concurrency tests, persistence tests, provider-specific timeout tests, and stricter JSON parsing.

## Limitations
This is an educational in-memory service, not a deployed HTTP API. Data is lost when the process exits. A real provider integration must implement `LlmClient`; API-key presence alone does not create an HTTP client. The included simple JSON helper intentionally handles flat string/null fields only. Idempotency is in-memory and process-local.

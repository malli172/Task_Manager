# API Contract

This document describes the Java-method API. It can be translated into OpenAPI if an HTTP adapter is added.

## Response conventions
Every operation returns `ApiResponse { statusCode: integer, body: object }`. Error responses use this exact envelope:

```json
{
  "error": {
    "code": "VALIDATION_ERROR",
    "message": "Validation failed",
    "details": [{ "field": "title", "issue": "must not be empty" }]
  }
}
```

`code` and `message` are strings. `details` is an array of field/issue objects; it is empty for non-validation errors.

## Operations

| Method | Parameters | Success |
|---|---|---:|
| createTask | request, idempotencyKey? | 201 |
| getTask | id | 200 |
| getAllTasks | none | 200 |
| updateTask | id, request | 200 |
| deleteTask | id | 200 |
| createTaskFromText | text, idempotencyKey? | 201 |
| createSubtask | parentId, request | 201 |
| listSubtasks | parentId | 200 |
| breakDownTask | id, idempotencyKey? | 201 |
| searchTasks | TaskQuery | 200 |

## Validation rules
- title and description are required and cannot be blank.
- completed must be exactly `true` or `false`.
- dueDate is optional; when present it must be a real ISO date (`YYYY-MM-DD`).
- priority must be `LOW`, `MEDIUM`, or `HIGH`.
- A subtask cannot itself have subtasks or be broken down.
- Deleting a parent removes its direct subtasks.

## Error codes and statuses

| HTTP-style status | Error code | Meaning |
|---:|---|---|
| 400 | VALIDATION_ERROR | Invalid request fields or unsupported subtask operation |
| 404 | NOT_FOUND | Requested task or parent ID does not exist |
| 422 | IDEMPOTENCY_CONFLICT | A previously used idempotency key is reused with different input |
| 502 | LLM_ERROR | LLM call failed, timed out, or returned invalid data |
| 503 | SERVICE_UNAVAILABLE | LLM service/key is unavailable |
| 500 | INTERNAL_ERROR | Unexpected unhandled error |

## Idempotency
An optional key may be supplied to createTask, createTaskFromText, and breakDownTask. Same key and same fingerprint returns the original result without repeating creation or parsing. Same key with different input returns 422. Failed requests are not stored.

## Query parameters
`TaskQuery` supports optional completed, priority, search text, dueBefore, dueAfter, sortBy (`id`, `title`, `dueDate`, `priority`), descending, page (1-based), and pageSize.

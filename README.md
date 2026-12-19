# Student Management API

A Student Management REST API built using Spring Boot, Hibernate, Spring Data JPA, and MySQL.

I built this project to practice real-world backend development concepts, including RESTful APIs, CRUD operations, DTOs, validation, exception handling, authentication, authorization, entity relationships, Spring AOP, and database management.

## Features

### Student Management
- Create student
- Get student by ID
- Get all students
- Update student
- Hard delete student
- Soft delete student
- Unique email validation
- Automatic creation and update timestamps

### Department Management
- Create department
- Get department by ID
- Get all departments
- Update department
- Delete department
- Department code normalization
- Duplicate department validation
- Associate students with departments
- Retrieve all students belonging to a department

### SportsClub Management
- Create sports club
- Get sports club by ID
- Get all sports clubs
- Update sports club
- Delete sports club
- Sports club code normalization
- Duplicate sports club validation
- Assign students to sports clubs
- Remove students from sports clubs
- Retrieve sports clubs associated with a student
- Retrieve students associated with a sports club

### Student Profile Management
- One-to-One relationship between Student and StudentProfile
- Create student profile along with student creation
- Retrieve student profile
- Update student profile independently
- Enum-based fields for gender and blood group
- Cascade operations and orphan removal

### Other Features
- Request and response DTOs
- Manual DTO-to-Entity and Entity-to-DTO mapping
- Validation using `@Valid`
- Global exception handling using `@RestControllerAdvice`
- Custom exceptions
- Structured success and error responses
- Field-level validation error responses
- Proper HTTP status codes
- MySQL database integration
- API key authentication
- Role-based authorization
- Servlet Filters
- Spring MVC Interceptors
- Spring AOP and custom annotations
- Execution-time monitoring

## Entity Relationships

The project currently implements the following relationships:

| Relationship | Type | Mapping |
|---|---|---|
| Student → StudentProfile | One-to-One | Unidirectional |
| Student → Department | Many-to-One | Unidirectional |
| Student → SportsClub | Many-to-Many | Unidirectional |

### Student and StudentProfile

A student can have one profile containing additional personal information.

The relationship uses:
- `@OneToOne`
- Cascade operations
- `orphanRemoval = true`

### Student and Department

Multiple students can belong to one department.

The relationship uses:
- `@ManyToOne`
- `FetchType.LAZY`

### Student and SportsClub

A student can join multiple sports clubs, and a sports club can have multiple students.

The relationship uses:
- `@ManyToMany`
- `FetchType.LAZY`
- `@JoinTable`

The join table is named `students_sports_club`.

The relationship is unidirectional, with Student owning the relationship.

No cascade operation is configured for the Many-to-Many relationship, preventing the accidental deletion of shared SportsClub records when modifying student associations.

## API Endpoints

### Student APIs

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/students` | Create a student | USER, ADMIN |
| GET | `/api/students/{id}` | Get student by ID | USER, ADMIN |
| GET | `/api/students` | Get all students | USER, ADMIN |
| PUT | `/api/students/{id}` | Update student | USER, ADMIN |
| DELETE | `/api/students/{id}` | Hard delete student | ADMIN only |
| PATCH | `/api/students/delete-soft/{id}` | Soft delete student | ADMIN only |

### Department APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/departments` | Create department |
| GET | `/api/departments` | Get all departments |
| GET | `/api/departments/{id}` | Get department by ID |
| PUT | `/api/departments/{id}` | Update department |
| DELETE | `/api/departments/{id}` | Delete department |
| GET | `/api/departments/{departmentId}/students` | Get students belonging to a department |

Department creation, update, and deletion are restricted to ADMIN.

### SportsClub APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/sports-club` | Create sports club |
| GET | `/api/sports-club` | Get all sports clubs |
| GET | `/api/sports-club/{id}` | Get sports club by ID |
| PUT | `/api/sports-club/{id}` | Update sports club |
| DELETE | `/api/sports-club/{id}` | Delete sports club |
| GET | `/api/sports-club/{sportClubId}/students` | Get students associated with a sports club |

SportsClub creation, update, and deletion are restricted to ADMIN.

### Student and SportsClub Relationship APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students/{studentId}/join-sport-club/{sportId}` | Assign student to a sports club |
| GET | `/api/students/{studentId}/sports-clubs` | Get sports clubs associated with a student |
| DELETE | `/api/students/{studentId}/remove-sport-club/{sportClubId}` | Remove student from a sports club |

These operations include validation for invalid IDs, duplicate associations, and missing relationships.

### Student Profile APIs

The project supports creating a student profile during student creation, as well as independently retrieving and updating a student's profile.

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- Jakarta Servlet API
- Spring AOP

## Exception Handling

This project uses `@RestControllerAdvice` for centralized exception handling.

Handled cases include:

- Resource not found
- Duplicate resource
- Validation errors
- Runtime exceptions
- General exceptions

Error responses are returned in a structured JSON format containing:

- Timestamp
- Success status
- HTTP status code
- Error
- Message
- Request path

Field-level validation errors are also returned in a structured format.

## Filters

This project uses Servlet Filters for API key authentication and role-based authorization.

### AuthenticationFilter

The authentication filter checks the `x-api-key` request header and assigns a role based on the validated API key.

For local testing:

| API Key | Role |
|---|---|
| `user-12345` | USER |
| `admin-67890` | ADMIN |

These API keys are for demonstration purposes only.

The authenticated role is stored using:

`request.setAttribute("authenticatedRole", role)`

If the API key is missing or invalid, the request is stopped and the API returns HTTP `401 Unauthorized`.

### AuthorizationFilter

The authorization filter retrieves the authenticated role using `request.getAttribute()`.

- USER can create, retrieve, and update students.
- ADMIN can perform all student operations.
- Only ADMIN can hard delete or soft delete students.
- Department and SportsClub management operations are restricted to ADMIN.

If a USER attempts a restricted operation, the API returns HTTP `403 Forbidden`.

Both filters are ordered using `@Order`:

1. `AuthenticationFilter` — `@Order(1)`
2. `AuthorizationFilter` — `@Order(2)`

## Spring MVC Interceptors

This project uses Spring MVC Interceptors for request logging and performance monitoring.

Both interceptors implement `HandlerInterceptor` and are registered using `WebMvcConfigurer` in `WebConfig`.

### LoggingInterceptor

The logging interceptor records:

- HTTP method
- Request URI
- Client IP address
- Authenticated user role
- Controller class name
- Controller method name
- HTTP response status
- Unresolved exception details, if available

It uses `preHandle()` to log incoming requests and `afterCompletion()` to log response status and exception details.

### PerformanceInterceptor

The performance interceptor measures request execution time using `System.nanoTime()`.

- `preHandle()` records the starting time.
- `afterCompletion()` calculates the elapsed time.
- Execution time is displayed in milliseconds.

### Interceptor Ordering

Both interceptors are registered in `WebConfig`:

1. `LoggingInterceptor` — order 1
2. `PerformanceInterceptor` — order 2

Both are configured for `/api/**` endpoints.

The `preHandle()` methods execute in registration order, while `afterCompletion()` executes in reverse order.

Requests rejected by authentication or authorization Filters do not reach these Interceptors.

## Spring AOP

This project uses Spring AOP to measure the execution time of selected service methods through a custom annotation.

### `@TrackExecutionTime`

A custom annotation is used to mark service methods whose execution time should be measured.

The annotation supports:

- `operation`: A descriptive name for the operation.
- `warnAfter`: The execution-time threshold in milliseconds for logging a slow-operation warning.

### `ExecutionTimeAspect`

The aspect uses `@Around` advice with `ProceedingJoinPoint` to:

- Execute the original service method using `proceed()`.
- Measure execution time using `System.nanoTime()`.
- Display elapsed time in milliseconds.
- Display a slow-operation warning when the configured threshold is reached.
- Preserve the original return value and allow exceptions to propagate.

This keeps execution-time measurement separate from business logic in the service layer.

## Success Responses

Successful responses are wrapped using a generic `ApiSuccessResponseDTO<T>`.

Example:

```json
{
  "timestamp": "2026-10-05T01:30:00",
  "success": true,
  "message": "Student retrieved successfully",
  "data": {
    "id": 1,
    "name": "Abc",
    "email": "abc@example.com"
  }
}
```

This provides a consistent response structure across API endpoints.

## What I Practiced

While building this project, I practiced:

### Core Backend Development
- RESTful CRUD operations
- Layered architecture
- Controller, Service, Repository structure
- DTOs
- Manual DTO mapping
- Generic response wrappers
- Validation using `@Valid`
- Custom exceptions
- Global exception handling
- Proper HTTP status codes

### Database and JPA
- MySQL database integration
- Hibernate fundamentals and internals
- Spring Data JPA
- Entity relationships
- One-to-One mapping
- Many-to-One mapping
- Many-to-Many mapping
- Lazy fetching
- Cascade operations
- Orphan removal
- Transaction management
- Dirty checking
- Derived query methods
- Custom JPQL queries
- Soft delete and hard delete

### Authentication and Authorization
- Servlet Filters
- `FilterChain`
- Filter ordering using `@Order`
- Reading HTTP request headers
- API key authentication
- Role-based authorization
- Sharing data between Filters and Interceptors using request attributes
- HTTP status codes `401 Unauthorized` and `403 Forbidden`

### Spring MVC
- `HandlerInterceptor`
- `preHandle()` and `afterCompletion()`
- Identifying controller methods using `HandlerMethod`
- Request logging
- Request execution-time measurement
- Registering interceptors using `WebMvcConfigurer`
- Interceptor ordering and path patterns

### Spring AOP
- Custom annotations using `@Target` and `@Retention`
- `@Around` advice
- `ProceedingJoinPoint`
- `proceed()`
- Service method execution-time measurement
- Configurable slow-operation warning thresholds
- Preserving method return values and exception propagation

## Project Status

This project is being developed incrementally while learning Java backend development and Spring Boot.

New features and backend concepts will continue to be added as the project evolves.
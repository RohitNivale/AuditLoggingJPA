import os, zipfile

readme_path = "/mnt/data/README_AuditLoggingJPA.md"
readme = # Audit Logging with JPA Entity Listeners

## Project Description

This project demonstrates an audit logging system built with Java, Jakarta Persistence (JPA), Hibernate ORM, and an embedded H2 database.

The application automatically records changes made to a persistent `Product` entity. Each audit entry stores the entity name, entity ID, action, timestamp, and username. JPA lifecycle callbacks capture the operations, while a `ThreadLocal` context provides the current user's identity.

## Technologies Used

- Java 17+
- Jakarta Persistence (JPA) 3.1
- Hibernate ORM 6
- Maven
- H2 Database
- Visual Studio Code

## Features

- `@EntityListeners` connects the entity to the audit listener.
- `@PrePersist` captures INSERT operations.
- `@PreUpdate` captures UPDATE operations.
- `@PreRemove` captures DELETE operations.
- `ThreadLocal` passes the current username to the listener.
- `AuditLog` stores the audit history.
- Hibernate automatically creates or updates database tables.
- Audit records are saved in the same transaction in this demonstration.

## Project Structure

```text
src/
└── main/
    ├── java/com/example/audit/
    │   ├── Main.java
    │   ├── Product.java
    │   ├── AuditLog.java
    │   ├── AuditListener.java
    │   ├── AuditContext.java
    │   ├── AuditEvent.java
    │   ├── AuditQueue.java
    │   └── AuditService.java
    └── resources/META-INF/
        └── persistence.xml
pom.xml
run.bat
README.md
```

## How to Run

### Prerequisites

- JDK 17 or later
- Apache Maven 3.8 or later
- Internet connection for the first Maven dependency download

Check the installations:

```bash
java -version
mvn -version
```

### Run in VS Code

1. Open the project folder in Visual Studio Code.
2. Open **Terminal → New Terminal**.
3. Run:

```bash
mvn clean compile exec:java
```

On Windows, you can also run `run.bat`.

## Demonstration

The demo performs the following operations:

| Operation | Product ID | User | Audit action |
|---|---|---|---|
| Create product | P-101 | rohit | INSERT |
| Update product price | P-101 | admin | UPDATE |
| Delete product | P-101 | rohit | DELETE |

After these operations, the application queries the `AuditLog` entity and prints the stored records. On a fresh database, the expected total is three audit records.

## Output Screenshots

Add your genuine screenshots captured after running the application. Save them in a folder named `screenshots` in the repository root, using the filenames below. GitHub will then display them in this README.

### 1. Application execution

Shows the Maven command and successful execution in the VS Code terminal.

![Application execution screenshot](screenshots/01-project-running.png)

### 2. Audit log output

Shows the INSERT, UPDATE, and DELETE records, including usernames and timestamps.

![Audit log output screenshot](screenshots/02-audit-log-output.png)

### 3. Project structure (optional)

Shows the Java source files and `persistence.xml` in the VS Code Explorer.

![Project structure screenshot](screenshots/03-project-structure.png)

## How It Works

1. `AuditContext` stores the current username using `ThreadLocal`.
2. JPA invokes the relevant callback in `AuditListener`.
3. The listener adds an `AuditEvent` to a thread-local queue.
4. `AuditService` drains the queue after flushing the business entity operation.
5. The service persists the corresponding `AuditLog` entities in the active transaction.
6. The application retrieves and displays the saved audit records.

## Database Configuration

The project uses an embedded H2 database. Hibernate schema generation is configured in `persistence.xml`:

```xml
<property name="hibernate.hbm2ddl.auto" value="update"/>
```

Hibernate creates or updates the tables automatically. The database files are stored in the project's `data` directory after the first run.

## Learning Outcomes

- Understanding JPA entity lifecycle callbacks.
- Implementing reusable entity listeners.
- Passing user context with `ThreadLocal`.
- Persisting audit history with Hibernate and JPA.
- Applying audit logging for traceability and debugging.

## Note

This is an educational example. In production, obtain the username from the authenticated security context, clear the `ThreadLocal` after every request, and review transaction, concurrency, and security requirements.

with open(readme_path, "w", encoding="utf-8") as f:
    f.write(readme)

zip_path = "/mnt/data/README_AuditLoggingJPA_Only.zip"
with zipfile.ZipFile(zip_path, "w", zipfile.ZIP_DEFLATED) as z:
    z.write(readme_path, arcname="README.md")

print(readme_path)
print(zip_path)

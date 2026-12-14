# Audit Logging with JPA Entity Listeners

A runnable Java 17 + Maven + Hibernate/JPA example. It automatically captures INSERT, UPDATE, and DELETE lifecycle events for `Product` and stores them in an `audit_logs` table in an embedded H2 database.

## Requirements
- JDK 17 or later
- Apache Maven 3.8+
- Internet connection for the first Maven dependency download

## Run in VS Code
1. Extract the ZIP file.
2. Open the extracted `AuditLoggingJPA` folder in VS Code.
3. Install the **Extension Pack for Java** if it is not already installed.
4. Open Terminal → New Terminal.
5. Confirm Java and Maven are installed:
   ```bash
   java -version
   mvn -version
   ```
6. Run:
   ```bash
   mvn clean compile exec:java
   ```

On Windows, you can also double-click `run.bat`.

## What happens
- Creates a product (`INSERT`) as user `rohit`.
- Changes its price (`UPDATE`) as user `admin`.
- Deletes it (`DELETE`) as user `rohit`.
- Prints the three audit records to the terminal.

Hibernate creates/updates the database schema automatically. The embedded database files are stored in the project's `data` folder after the first run.

## Design note
JPA lifecycle callbacks run during entity persistence operations. To avoid re-entering the same persistence context from inside a callback, `AuditListener` places lightweight audit events in a `ThreadLocal` queue. The service flushes the business operation and persists the queued `AuditLog` entities in the same transaction. `AuditContext` supplies the current username through a `ThreadLocal`.

In a web application, set the authenticated username at the start of each request and always call `AuditContext.clear()` in a `finally` block (or use a request filter/interceptor).

## Project structure
```text
AuditLoggingJPA/
├── pom.xml
├── run.bat
├── README.md
└── src/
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
        └── resources/META-INF/persistence.xml
```

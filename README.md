# Todo Servlet JSP JDBC

A simple To-Do List CRUD web app using Servlet, JSP, plain JDBC, Maven, Tomcat 10, and PostgreSQL.

## Requirements

- Java 17
- Maven 3.9+
- Apache Tomcat 10
- PostgreSQL

## Database Setup

Create the database, then run the table script:

```bash
createdb -U postgres todo_db
psql -U postgres -d todo_db -f src/main/resources/schema.sql
```

Default connection settings:

```text
URL: jdbc:postgresql://localhost:5432/todo_db
Username: postgres
Password: postgres
```

You can override them with environment variables:

```bash
export TODO_DB_URL="jdbc:postgresql://localhost:5432/todo_db"
export TODO_DB_USERNAME="postgres"
export TODO_DB_PASSWORD="your_password"
```

Or with JVM system properties:

```bash
-Dtodo.db.url=jdbc:postgresql://localhost:5432/todo_db
-Dtodo.db.username=postgres
-Dtodo.db.password=your_password
```

## Build

```bash
mvn clean package
```

The WAR file will be generated at:

```text
target/todo-app.war
```

## Deploy To Tomcat 10

Copy `target/todo-app.war` into Tomcat's `webapps` directory, then start Tomcat.

Open:

```text
http://localhost:8080/todo-app/todos
```

## Features

- List todos
- Add todo
- Edit todo
- Delete todo
- Toggle completed status

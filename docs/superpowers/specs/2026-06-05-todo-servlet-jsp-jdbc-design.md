# Todo Servlet JSP JDBC Design

## Goal

Build a simple To-Do List CRUD web application using Maven, Tomcat 10, Jakarta Servlet, JSP, and plain JDBC with PostgreSQL.

## Architecture

The app is a Maven WAR project. `TodoServlet` handles browser requests at `/todos`, delegates database work to `TodoDAO`, and forwards HTML rendering to JSP files under `WEB-INF/views`. `DBConnection` owns JDBC connection creation from environment variables or JVM system properties.

## Data Model

The PostgreSQL table is `todos` with `id`, `title`, `description`, `completed`, and `created_at`. `title` is required, `description` is optional, `completed` defaults to false, and `created_at` defaults to the current timestamp.

## User Flow

Users can view all todos, create a new todo, edit an existing todo, delete a todo, and toggle completion. Invalid form submissions return to the form with an error message instead of writing bad data.

## Error Handling

JDBC failures are wrapped by the servlet as server errors. Form validation errors are handled in the servlet and displayed in the JSP form.

## Testing

Unit tests cover input validation. The full project can be compiled with Maven when Maven is installed. In this environment, source compilation is verified directly with `javac` and downloaded dependency JARs.

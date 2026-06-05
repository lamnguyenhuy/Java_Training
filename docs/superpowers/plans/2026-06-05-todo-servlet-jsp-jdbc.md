# Todo Servlet JSP JDBC Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build a Maven WAR To-Do List CRUD app using Tomcat 10, JSP, Servlet, JDBC, and PostgreSQL.

**Architecture:** The servlet layer handles routing and form validation, the DAO layer handles JDBC SQL, the model layer carries todo data, and JSP files render list/form views. Database connection settings come from environment variables or Java system properties.

**Tech Stack:** Java 17, Maven WAR, Jakarta Servlet 6, JSP, PostgreSQL JDBC driver, JUnit 5.

---

### Task 1: Project Skeleton And Validation Test

**Files:**
- Create: `pom.xml`
- Create: `.gitignore`
- Create: `src/test/java/com/example/todo/util/TodoValidatorTest.java`

- [ ] Add Maven WAR config with Java 17, Jakarta Servlet API, PostgreSQL JDBC, JUnit 5, and Maven WAR plugin.
- [ ] Add `.gitignore` entries for Maven build output, IDE files, OS files, and temporary dependency downloads.
- [ ] Write a failing JUnit test that expects blank todo titles to be invalid and trimmed titles to be valid.
- [ ] Run test compilation and confirm it fails because `TodoValidator` does not exist.

### Task 2: Core Java Classes

**Files:**
- Create: `src/main/java/com/example/todo/model/Todo.java`
- Create: `src/main/java/com/example/todo/util/TodoValidator.java`
- Create: `src/main/java/com/example/todo/util/DBConnection.java`
- Create: `src/main/java/com/example/todo/dao/TodoDAO.java`

- [ ] Implement `Todo` with fields, constructors, getters, and setters.
- [ ] Implement `TodoValidator.isValidTitle(String title)` so the failing test passes.
- [ ] Implement `DBConnection.getConnection()` with env/system-property fallback.
- [ ] Implement `TodoDAO` CRUD methods using prepared statements.

### Task 3: Servlet And JSP Views

**Files:**
- Create: `src/main/java/com/example/todo/servlet/TodoServlet.java`
- Create: `src/main/webapp/index.jsp`
- Create: `src/main/webapp/WEB-INF/views/todo-list.jsp`
- Create: `src/main/webapp/WEB-INF/views/todo-form.jsp`
- Create: `src/main/webapp/assets/css/style.css`

- [ ] Implement `/todos` routing for list, new, edit, delete, toggle, create, and update.
- [ ] Implement JSP list page for table display and row actions.
- [ ] Implement JSP form page for create/edit with validation error display.
- [ ] Add simple CSS for readable layout.

### Task 4: Database Script And Docs

**Files:**
- Create: `src/main/resources/schema.sql`
- Create: `README.md`

- [ ] Add PostgreSQL DDL for database/table setup.
- [ ] Document prerequisites, database setup, environment variables, build command, and Tomcat deployment.

### Task 5: Verification And GitHub

- [ ] Run validation tests or direct Java compilation depending on local tool availability.
- [ ] Run `git status --short` and verify only intended files are staged.
- [ ] Commit app files without touching existing unrelated untracked files.
- [ ] Push the commit to `origin/main` if credentials are available.

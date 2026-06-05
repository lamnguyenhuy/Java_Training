<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.example.todo.model.Todo" %>
<%!
    private String h(String value) {
        if (value == null) {
            return "";
        }
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
%>
<%
    List<Todo> todos = (List<Todo>) request.getAttribute("todos");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Todo List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<main class="page">
    <section class="toolbar">
        <div>
            <h1>Todo List</h1>
            <p>Servlet, JSP, JDBC, and PostgreSQL</p>
        </div>
        <a class="button" href="${pageContext.request.contextPath}/todos?action=new">Add Todo</a>
    </section>

    <section class="panel">
        <% if (todos == null || todos.isEmpty()) { %>
            <p class="empty">No todos yet.</p>
        <% } else { %>
            <table>
                <thead>
                <tr>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Status</th>
                    <th>Created</th>
                    <th class="actions">Actions</th>
                </tr>
                </thead>
                <tbody>
                <% for (Todo todo : todos) { %>
                    <tr>
                        <td><%= h(todo.getTitle()) %></td>
                        <td><%= h(todo.getDescription()) %></td>
                        <td>
                            <span class="badge <%= todo.isCompleted() ? "done" : "open" %>">
                                <%= todo.isCompleted() ? "Done" : "Open" %>
                            </span>
                        </td>
                        <td><%= todo.getCreatedAt() == null ? "" : todo.getCreatedAt() %></td>
                        <td class="actions">
                            <a href="${pageContext.request.contextPath}/todos?action=toggle&id=<%= todo.getId() %>">Toggle</a>
                            <a href="${pageContext.request.contextPath}/todos?action=edit&id=<%= todo.getId() %>">Edit</a>
                            <a class="danger" href="${pageContext.request.contextPath}/todos?action=delete&id=<%= todo.getId() %>"
                               onclick="return confirm('Delete this todo?')">Delete</a>
                        </td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        <% } %>
    </section>
</main>
</body>
</html>

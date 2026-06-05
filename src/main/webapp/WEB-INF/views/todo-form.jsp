<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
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
    Todo todo = (Todo) request.getAttribute("todo");
    String formAction = (String) request.getAttribute("formAction");
    String error = (String) request.getAttribute("error");
    boolean editMode = "update".equals(formAction);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= editMode ? "Edit Todo" : "Add Todo" %></title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<main class="page narrow">
    <section class="toolbar">
        <div>
            <h1><%= editMode ? "Edit Todo" : "Add Todo" %></h1>
            <p><a href="${pageContext.request.contextPath}/todos">Back to list</a></p>
        </div>
    </section>

    <section class="panel">
        <% if (error != null) { %>
            <p class="error"><%= h(error) %></p>
        <% } %>

        <form method="post" action="${pageContext.request.contextPath}/todos?action=<%= h(formAction) %>">
            <% if (editMode) { %>
                <input type="hidden" name="id" value="<%= todo.getId() %>">
            <% } %>

            <label for="title">Title</label>
            <input id="title" name="title" type="text" value="<%= h(todo.getTitle()) %>" required maxlength="255">

            <label for="description">Description</label>
            <textarea id="description" name="description" rows="5"><%= h(todo.getDescription()) %></textarea>

            <label class="checkbox">
                <input type="checkbox" name="completed" <%= todo.isCompleted() ? "checked" : "" %>>
                Completed
            </label>

            <div class="form-actions">
                <button type="submit" class="button"><%= editMode ? "Update" : "Create" %></button>
                <a href="${pageContext.request.contextPath}/todos">Cancel</a>
            </div>
        </form>
    </section>
</main>
</body>
</html>

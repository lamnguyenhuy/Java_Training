package com.example.todo.servlet;

import com.example.todo.dao.TodoDAO;
import com.example.todo.model.Todo;
import com.example.todo.util.TodoValidator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/todos")
public class TodoServlet extends HttpServlet {
    private static final String LIST_VIEW = "/WEB-INF/views/todo-list.jsp";
    private static final String FORM_VIEW = "/WEB-INF/views/todo-form.jsp";

    private final TodoDAO todoDAO = new TodoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            if ("new".equals(action)) {
                showCreateForm(request, response);
            } else if ("edit".equals(action)) {
                showEditForm(request, response);
            } else if ("delete".equals(action)) {
                deleteTodo(request, response);
            } else if ("toggle".equals(action)) {
                toggleTodo(request, response);
            } else {
                listTodos(request, response);
            }
        } catch (SQLException exception) {
            throw new ServletException("Database operation failed", exception);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            if ("update".equals(action)) {
                updateTodo(request, response);
            } else {
                createTodo(request, response);
            }
        } catch (SQLException exception) {
            throw new ServletException("Database operation failed", exception);
        }
    }

    private void listTodos(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        request.setAttribute("todos", todoDAO.findAll());
        request.getRequestDispatcher(LIST_VIEW).forward(request, response);
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("todo", new Todo());
        request.setAttribute("formAction", "create");
        request.getRequestDispatcher(FORM_VIEW).forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = parseId(request);
        Todo todo = todoDAO.findById(id);
        if (todo == null) {
            response.sendRedirect(request.getContextPath() + "/todos");
            return;
        }

        request.setAttribute("todo", todo);
        request.setAttribute("formAction", "update");
        request.getRequestDispatcher(FORM_VIEW).forward(request, response);
    }

    private void createTodo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        Todo todo = readTodoFromRequest(request);
        if (!TodoValidator.isValidTitle(todo.getTitle())) {
            forwardInvalidForm(request, response, todo, "create");
            return;
        }

        todo.setTitle(todo.getTitle().trim());
        todoDAO.create(todo);
        response.sendRedirect(request.getContextPath() + "/todos");
    }

    private void updateTodo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        Todo todo = readTodoFromRequest(request);
        todo.setId(parseId(request));
        if (!TodoValidator.isValidTitle(todo.getTitle())) {
            forwardInvalidForm(request, response, todo, "update");
            return;
        }

        todo.setTitle(todo.getTitle().trim());
        todoDAO.update(todo);
        response.sendRedirect(request.getContextPath() + "/todos");
    }

    private void deleteTodo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        todoDAO.delete(parseId(request));
        response.sendRedirect(request.getContextPath() + "/todos");
    }

    private void toggleTodo(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        todoDAO.toggleCompleted(parseId(request));
        response.sendRedirect(request.getContextPath() + "/todos");
    }

    private Todo readTodoFromRequest(HttpServletRequest request) {
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        boolean completed = request.getParameter("completed") != null;
        return new Todo(title, description, completed);
    }

    private void forwardInvalidForm(HttpServletRequest request, HttpServletResponse response, Todo todo, String formAction)
            throws ServletException, IOException {
        request.setAttribute("todo", todo);
        request.setAttribute("formAction", formAction);
        request.setAttribute("error", "Title is required.");
        request.getRequestDispatcher(FORM_VIEW).forward(request, response);
    }

    private int parseId(HttpServletRequest request) {
        return Integer.parseInt(request.getParameter("id"));
    }
}

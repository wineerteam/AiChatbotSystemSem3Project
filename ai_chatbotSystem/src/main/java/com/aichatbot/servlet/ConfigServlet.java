package com.aichatbot.servlet;

import com.aichatbot.dao.ConfigDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

@WebServlet("/admin/config")
public class ConfigServlet extends HttpServlet {
    private final ConfigDAO configDAO = new ConfigDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || !(session.getAttribute("user") instanceof com.aichatbot.model.User user) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        if (user.getRole() != com.aichatbot.model.User.Role.ADMIN) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
            return;
        }
        try {
            Map<String, String> all = configDAO.getAll();
            req.setAttribute("configMap", all);
            req.getRequestDispatcher("/jsp/config.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || !(session.getAttribute("user") instanceof com.aichatbot.model.User user)) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        if (user.getRole() != com.aichatbot.model.User.Role.ADMIN) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
            return;
        }
        String key = req.getParameter("key");
        String value = req.getParameter("value");
        try {
            configDAO.set(key, value);
            resp.sendRedirect(req.getContextPath() + "/admin/config");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

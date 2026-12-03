package com.bookstore.servlet;

import java.io.IOException;
import java.util.LinkedHashMap;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect("login.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if ("student".equals(user) && "java123".equals(pass)) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            session.setAttribute("cart", new LinkedHashMap<Integer, Integer>());

            resp.sendRedirect(resp.encodeRedirectURL("catalog"));
        } else {
            resp.setContentType("text/html");
            resp.getWriter().println("<p style='color:red; margin-left:40px;'>Invalid username or password!</p>");
            req.getRequestDispatcher("/login.html").include(req, resp);
        }
    }
}
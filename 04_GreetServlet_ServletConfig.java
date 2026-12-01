package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;

// Section 5 - ServletConfig example (per-servlet init parameter)
@WebServlet(urlPatterns = "/greet",
        initParams = @WebInitParam(name = "greeting", value = "Welcome"))
public class GreetServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String g = getServletConfig().getInitParameter("greeting");  // Welcome
        resp.getWriter().println(g + "!");
    }
}

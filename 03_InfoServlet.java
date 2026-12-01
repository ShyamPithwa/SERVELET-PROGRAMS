package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

// Section 3.6 - Request information servlet
// Try: http://localhost:8080/MyApp/info?name=Asha
@WebServlet("/info")
public class InfoServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<p>Method: " + req.getMethod() + "</p>");
        out.println("<p>URI: " + req.getRequestURI() + "</p>");
        out.println("<p>Browser: " + req.getHeader("User-Agent") + "</p>");
        out.println("<p>Client IP: " + req.getRemoteAddr() + "</p>");
        out.println("<p>name param: " + req.getParameter("name") + "</p>");
    }
}

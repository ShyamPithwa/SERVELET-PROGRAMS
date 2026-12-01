package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

// Section 7 - include example (reusable header/footer)
// Needs servlets mapped to /header and /footer that print their own HTML
@WebServlet("/page")
public class IncludeDemoServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        req.getRequestDispatcher("/header").include(req, resp);   // header's output appears here
        out.println("<p>Main page content</p>");
        req.getRequestDispatcher("/footer").include(req, resp);
    }
}

package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

// Section 8 - Handling GET and POST
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect("register.html");       // show the form if opened directly
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");        // before reading parameters
        String name   = req.getParameter("name");
        String gender = req.getParameter("gender");
        String city   = req.getParameter("city");
        String[] skills = req.getParameterValues("skill");   // null if none ticked

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<h2>Registration Details</h2>");
        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Gender: " + gender + "</p>");
        out.println("<p>City: " + city + "</p>");
        out.println("<p>Skills: " + (skills == null ? "none" : String.join(", ", skills)) + "</p>");
    }
}

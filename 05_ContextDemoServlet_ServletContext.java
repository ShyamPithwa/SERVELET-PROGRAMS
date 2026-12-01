package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;

// Section 5 - ServletContext example (application-wide parameter)
// Needs <context-param> appName in web.xml (see 14_web.xml)
@WebServlet("/context")
public class ContextDemoServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        ServletContext ctx = getServletContext();
        String app = ctx.getInitParameter("appName");          // from <context-param>
        resp.getWriter().println("Application: " + app);
        resp.getWriter().println("Server: " + ctx.getServerInfo());
        resp.getWriter().println("Real path: " + ctx.getRealPath("/"));
        ctx.log("ContextDemoServlet was called");               // write to server log
    }
}

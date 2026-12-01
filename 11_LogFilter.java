package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

// Section 10.1 - Logging filter: runs for every URL
@WebFilter("/*")
public class LogFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        long start = System.currentTimeMillis();
        System.out.println("Request: " + r.getMethod() + " " + r.getRequestURI());
        chain.doFilter(req, resp);                       // go on to the next filter/servlet
        System.out.println("Took " + (System.currentTimeMillis() - start) + " ms");
    }
}

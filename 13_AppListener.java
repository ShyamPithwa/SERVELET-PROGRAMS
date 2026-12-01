package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.*;
import java.util.concurrent.atomic.AtomicInteger;

// Section 10.2 - Listener: count active users and initialise data at startup
@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    private static final AtomicInteger activeUsers = new AtomicInteger();

    @Override
    public void contextInitialized(ServletContextEvent e) {
        // runs once when the app starts: load data, set up shared objects
        e.getServletContext().setAttribute("appStarted", new java.util.Date());
        System.out.println("Application started");
    }

    @Override
    public void contextDestroyed(ServletContextEvent e) {
        System.out.println("Application stopped");
    }

    @Override
    public void sessionCreated(HttpSessionEvent e) {
        int n = activeUsers.incrementAndGet();
        e.getSession().getServletContext().setAttribute("activeUsers", n);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent e) {
        int n = activeUsers.decrementAndGet();
        e.getSession().getServletContext().setAttribute("activeUsers", n);
    }
}

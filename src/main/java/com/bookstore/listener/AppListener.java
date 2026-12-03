package com.bookstore.listener;

import java.util.ArrayList;
import java.util.List;

import com.bookstore.model.Book;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent e) {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Head First Java", "Kathy Sierra", 650));
        books.add(new Book(2, "Effective Java", "Joshua Bloch", 720));
        books.add(new Book(3, "Clean Code", "Robert Martin", 590));
        books.add(new Book(4, "Jakarta EE Cookbook", "Elder Moraes", 810));

        // Store in ServletContext (application scope) so all servlets and users can read it
        e.getServletContext().setAttribute("catalogue", books);
        System.out.println("BookStore started: catalogue loaded with " + books.size() + " books.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent e) {
        System.out.println("BookStore stopped.");
    }
}
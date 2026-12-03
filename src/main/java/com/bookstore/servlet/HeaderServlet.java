package com.bookstore.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/header")
public class HeaderServlet extends HttpServlet {

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String user = (session != null) ? (String) session.getAttribute("user") : "Guest";

        int cartCount = 0;
        if (session != null && session.getAttribute("cart") != null) {
            Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
            for (int qty : cart.values()) {
                cartCount += qty;
            }
        }

        PrintWriter out = resp.getWriter();
        out.println("<div style='background:#2c3e50; color:white; padding:12px 20px; font-family:Arial,sans-serif; display:flex; justify-content:space-between; align-items:center;'>");
        out.println("  <div><strong>Online Book Store</strong> &nbsp;|&nbsp; Welcome, " + user + "</div>");
        out.println("  <div>");
        out.println("    <a href='" + resp.encodeURL("catalog") + "' style='color:white; margin-right:15px;'>Catalogue</a>");
        out.println("    <a href='" + resp.encodeURL("cart") + "' style='color:white; margin-right:15px;'>Cart (" + cartCount + ")</a>");
        out.println("    <a href='" + resp.encodeURL("logout") + "' style='color:#ff9999;'>Logout</a>");
        out.println("  </div>");
        out.println("</div><br>");
    }
}
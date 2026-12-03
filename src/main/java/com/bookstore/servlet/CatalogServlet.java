package com.bookstore.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.bookstore.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/catalog")
public class CatalogServlet extends HttpServlet {

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><body style='font-family:Arial,sans-serif; margin:20px;'>");
        req.getRequestDispatcher("/header").include(req, resp);

        out.println("<h2>Book Catalogue</h2>");
        out.println("<table border='1' cellpadding='8' cellspacing='0' style='border-collapse:collapse; width:70%;'>");
        out.println("  <tr style='background:#f2f2f2;'><th>ID</th><th>Title</th><th>Author</th><th>Price (Rs.)</th><th>Action</th></tr>");

        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");
        if (books != null) {
            for (Book b : books) {
                String addUrl = resp.encodeURL("cart?action=add&id=" + b.getId());
                out.println("  <tr>");
                out.println("    <td>" + b.getId() + "</td>");
                out.println("    <td>" + b.getTitle() + "</td>");
                out.println("    <td>" + b.getAuthor() + "</td>");
                out.println("    <td>" + b.getPrice() + "</td>");
                out.println("    <td><a href='" + addUrl + "'>Add to Cart</a></td>");
                out.println("  </tr>");
            }
        }

        out.println("</table>");
        out.println("</body></html>");
    }
}
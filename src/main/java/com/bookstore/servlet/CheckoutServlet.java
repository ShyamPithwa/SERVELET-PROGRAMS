package com.bookstore.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;

import com.bookstore.model.Book;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.sendRedirect(resp.encodeRedirectURL("cart"));
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");

        if (cart == null || cart.isEmpty()) {
            resp.sendRedirect(resp.encodeRedirectURL("catalog"));
            return;
        }

        double grandTotal = 0;
        StringBuilder itemsHtml = new StringBuilder("<ul>");
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            int bookId = entry.getKey();
            int qty = entry.getValue();
            Book book = books.stream().filter(b -> b.getId() == bookId).findFirst().orElse(null);
            if (book != null) {
                double subtotal = book.getPrice() * qty;
                grandTotal += subtotal;
                itemsHtml.append("<li>").append(book.getTitle())
                         .append(" &times; ").append(qty)
                         .append(" = Rs. ").append(subtotal).append("</li>");
            }
        }
        itemsHtml.append("</ul>");

        // Clear the cart after placing the order
        cart.clear();

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body style='font-family:Arial,sans-serif; margin:20px;'>");
        req.getRequestDispatcher("/header").include(req, resp);

        out.println("<h2>Order Confirmed!</h2>");
        out.println("<p>Thank you for your purchase. Here is your order summary:</p>");
        out.println(itemsHtml.toString());
        out.println("<p><strong>Total Paid: Rs. " + grandTotal + "</strong></p>");
        out.println("<p><a href='" + resp.encodeURL("catalog") + "'>Continue Shopping</a></p>");
        out.println("</body></html>");
    }
}
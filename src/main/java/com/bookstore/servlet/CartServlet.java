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

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Map<Integer, Integer> cart = (Map<Integer, Integer>) session.getAttribute("cart");
        List<Book> books = (List<Book>) getServletContext().getAttribute("catalogue");

        String action = req.getParameter("action");
        String idParam = req.getParameter("id");

        if ("add".equals(action) && idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                boolean exists = books != null && books.stream().anyMatch(b -> b.getId() == id);
                if (!exists) {
                    resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Book not found");
                    return;
                }
                cart.merge(id, 1, Integer::sum);
                resp.sendRedirect(resp.encodeRedirectURL("cart"));
                return;
            } catch (NumberFormatException e) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid book ID");
                return;
            }
        } else if ("remove".equals(action) && idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                cart.remove(id);
                resp.sendRedirect(resp.encodeRedirectURL("cart"));
                return;
            } catch (NumberFormatException e) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid book ID");
                return;
            }
        }

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><body style='font-family:Arial,sans-serif; margin:20px;'>");
        req.getRequestDispatcher("/header").include(req, resp);
        out.println("<h2>Your Shopping Cart</h2>");

        if (cart.isEmpty()) {
            out.println("<p>Your cart is empty. <a href='" + resp.encodeURL("catalog") + "'>Browse Catalogue</a></p>");
        } else {
            out.println("<table border='1' cellpadding='8' cellspacing='0' style='border-collapse:collapse; width:70%;'>");
            out.println("  <tr style='background:#f2f2f2;'><th>Title</th><th>Price (Rs.)</th><th>Qty</th><th>Subtotal (Rs.)</th><th>Action</th></tr>");

            double grandTotal = 0;
            for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
                int bookId = entry.getKey();
                int qty = entry.getValue();

                Book book = books.stream().filter(b -> b.getId() == bookId).findFirst().orElse(null);
                if (book != null) {
                    double subtotal = book.getPrice() * qty;
                    grandTotal += subtotal;
                    String removeUrl = resp.encodeURL("cart?action=remove&id=" + bookId);

                    out.println("  <tr>");
                    out.println("    <td>" + book.getTitle() + "</td>");
                    out.println("    <td>" + book.getPrice() + "</td>");
                    out.println("    <td>" + qty + "</td>");
                    out.println("    <td>" + subtotal + "</td>");
                    out.println("    <td><a href='" + removeUrl + "'>Remove</a></td>");
                    out.println("  </tr>");
                }
            }

            out.println("  <tr><td colspan='3' align='right'><strong>Total:</strong></td><td colspan='2'><strong>Rs. " + grandTotal + "</strong></td></tr>");
            out.println("</table><br>");

            out.println("<form action='" + resp.encodeURL("checkout") + "' method='post'>");
            out.println("  <button type='submit' style='padding:8px 16px; cursor:pointer;'>Proceed to Checkout</button>");
            out.println("</form>");
        }

        out.println("</body></html>");
    }
}
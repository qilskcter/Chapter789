package com.example.cookie;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "cart";
        }

        String url = "/loadProducts";
        if (action.equals("cart")) {
            updateCart(request);
            url = "/cart.jsp";
        } else if (action.equals("checkout")) {
            url = "/checkout.html";
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    private void updateCart(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
        }

        String productCode = request.getParameter("productCode");
        String quantityString = request.getParameter("quantity");

        if (productCode != null && !productCode.isEmpty()) {
            int quantity = parseQuantity(quantityString);
            Product product = ProductIO.getProduct(productCode);
            if (product != null) {
                LineItem item = new LineItem(product, quantity);
                if (quantity > 0) {
                    cart.addItem(item);
                } else {
                    cart.removeItem(item);
                }
            }
        }

        session.setAttribute("cart", cart);
    }

    private int parseQuantity(String quantityString) {
        try {
            int quantity = Integer.parseInt(quantityString);
            return quantity < 0 ? 1 : quantity;
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}

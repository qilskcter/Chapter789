package com.example.cookie;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/download")
public class DownloadServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        if (action == null) {
            action = "viewAlbums";
        }

        String url = "/loadProducts";
        if (action.equals("checkUser")) {
            url = checkUser(request);
        } else if (action.equals("viewCookies")) {
            url = "/view_cookies.jsp";
        } else if (action.equals("deleteCookies")) {
            url = deleteCookies(request, response);
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        String action = request.getParameter("action");
        String url = "/loadProducts";

        if ("registerUser".equals(action)) {
            url = registerUser(request, response);
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    private String checkUser(HttpServletRequest request) {
        String productCode = request.getParameter("productCode");
        HttpSession session = request.getSession();

        Product product = ProductIO.getProduct(productCode);
        session.setAttribute("product", product);

        User user = (User) session.getAttribute("user");
        if (user != null) {
            return "/" + product.getCode() + "_download.jsp";
        }

        String email = CookieUtil.getCookieValue(request.getCookies(), "userEmail");
        if (email.isEmpty()) {
            return "/register.jsp";
        }

        String path = getServletContext().getRealPath("/WEB-INF/EmailList.txt");
        user = UserIO.getUser(email, path);
        if (user == null) {
            return "/register.jsp";
        }

        session.setAttribute("user", user);
        return "/" + product.getCode() + "_download.jsp";
    }

    private String registerUser(HttpServletRequest request, HttpServletResponse response) {
        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");

        User user = new User(firstName, lastName, email);

        String path = getServletContext().getRealPath("/WEB-INF/EmailList.txt");
        UserIO.add(user, path);

        HttpSession session = request.getSession();
        session.setAttribute("user", user);

        addCookie(response, "userEmail", email);
        addCookie(response, "firstNameCookie", firstName);

        Product product = (Product) session.getAttribute("product");
        if (product == null) {
            return "/loadProducts";
        }
        return "/" + product.getCode() + "_download.jsp";
    }

    private void addCookie(HttpServletResponse response, String name, String value) {
        Cookie cookie = new Cookie(name, value);
        cookie.setMaxAge(60 * 60 * 24 * 365 * 3);
        cookie.setPath("/");
        response.addCookie(cookie);
    }

    private String deleteCookies(HttpServletRequest request, HttpServletResponse response) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setMaxAge(0);
                cookie.setPath("/");
                response.addCookie(cookie);
            }
        }
        return "/delete_cookies.jsp";
    }
}

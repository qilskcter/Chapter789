<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="style.css" type="text/css">
</head>
<body>
    <h1>Shopping</h1>

    <c:if test="${cookie.firstNameCookie.value != null}">
        <p>Welcome back, <c:out value="${cookie.firstNameCookie.value}"/></p>
    </c:if>

    <c:if test="${not empty cookie.userEmail.value}">
        <p>User Email: <c:out value="${cookie.userEmail.value}"/></p>
    </c:if>

    <h2>List of albums</h2>

    <table>
        <tr>
            <th>Album</th>
            <th>Price</th>
            <th>Download</th>
            <th>Cart</th>
        </tr>
        <c:forEach var="product" items="${products}">
            <tr>
                <td><c:out value="${product.description}"/></td>
                <td><c:out value="${product.priceCurrencyFormat}"/></td>
                <td>
                    <a href="download?action=checkUser&amp;productCode=<c:out value='${product.code}'/>">Download</a>
                </td>
                <td>
                    <form action="cart" method="post" class="inline-form">
                        <input type="hidden" name="productCode" value="<c:out value='${product.code}'/>">
                        <input type="submit" value="Add To Cart">
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <p><a href="cart?action=cart">View Cart</a></p>
    <p><a href="download?action=viewCookies">View all cookies</a> | <a href="download?action=deleteCookies">Delete cookies</a></p>
    <p><a href="register.jsp">Email Register</a> | <a href="email.jsp">Join our email list</a></p>
</body>
</html>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
    <h1>Your cart</h1>

    <table>
        <tr>
            <th>Quantity</th>
            <th>Description</th>
            <th>Price</th>
            <th>Amount</th>
            <th></th>
        </tr>
        <c:forEach var="item" items="${cart.items}">
            <tr>
                <td>
                    <form action="cart" method="post">
                        <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>">
                        <input type="text" name="quantity" value="<c:out value='${item.quantity}'/>" id="quantity">
                        <input type="submit" value="Update">
                    </form>
                </td>
                <td><c:out value="${item.product.description}"/></td>
                <td><c:out value="${item.product.priceCurrencyFormat}"/></td>
                <td><c:out value="${item.totalCurrencyFormat}"/></td>
                <td>
                    <a href="cart?productCode=<c:out value='${item.product.code}'/>&amp;quantity=0">Remove Item</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <p><b>To change the quantity</b>, enter the new quantity and click on the Update button.</p>

    <form action="cart" method="post">
        <input type="hidden" name="action" value="shop">
        <input type="submit" value="Continue Shopping">
    </form>

    <form action="cart" method="post">
        <input type="hidden" name="action" value="checkout">
        <input type="submit" value="Checkout">
    </form>
</body>
</html>

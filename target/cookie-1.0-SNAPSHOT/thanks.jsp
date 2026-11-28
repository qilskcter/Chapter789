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
    <h1>Thanks for joining our email list</h1>

    <p>Here is the information that you entered:</p>

    <label>Email:</label>
    <span><c:out value="${sessionScope.user.email}"/></span><br>
    <label>First Name:</label>
    <span><c:out value="${sessionScope.user.firstName}"/></span><br>
    <label>Last Name:</label>
    <span><c:out value="${sessionScope.user.lastName}"/></span><br>

    <p>This email address was added to our list on <c:out value="${requestScope.currentDate}"/></p>

    <c:if test="${not empty sessionScope.users[0]}">
        <p>The first address on our list is
           <c:out value="${sessionScope.users[0].email}"/>
           <c:if test="${not empty sessionScope.users[1]}">
               <br>The second address on our list is
               <c:out value="${sessionScope.users[1].email}"/>
           </c:if>
        </p>
    </c:if>

    <p>For customer service, contact <c:out value="${initParam.custServEmail}"/></p>

    <p>To enter another email address, click on the Back button in your
       browser or the Return button shown below.</p>

    <form action="emailList" method="post">
        <input type="hidden" name="action" value="join">
        <input type="submit" value="Return">
    </form>

    <p><a href="loadProducts">Back to Shopping</a></p>
</body>
</html>

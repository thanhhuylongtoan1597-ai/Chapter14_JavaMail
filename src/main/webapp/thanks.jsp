<%@ page contentType="text/html;charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thanks for joining</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>

    <h1>Thanks for joining our email list</h1>

    <p>Here is the information that you entered:</p>

    <label>Email:</label>
    <span><c:out value="${user.email}"/></span><br>

    <label>First Name:</label>
    <span><c:out value="${user.firstName}"/></span><br>

    <label>Last Name:</label>
    <span><c:out value="${user.lastName}"/></span><br>

    <p>
        <strong>
            <c:out value="${mailMessage}"/>
        </strong>
    </p>

    <p>To enter another email address, click on
       the Return button below.</p>

    <form action="${pageContext.request.contextPath}/emailList"
          method="get">

        <input type="hidden" name="action" value="join">

        <input type="submit" value="Return">
    </form>

</body>
</html>

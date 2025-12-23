
<%@ page language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>View Students</title>
</head>
<body>

<h2>Student List</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Author</th>
        <th>genre</th>
        <th>price</th>
    </tr>

    <c:forEach var="s" items="${id}">
        <tr>
            <td>${s.id}</td>
            <td>${s.name}</td>
            <td>${s.author}</td>
            <td>${s.genre}</td>
            <td>${s.price}</td>
        </tr>
    </c:forEach>
</table>

</body>
</html>

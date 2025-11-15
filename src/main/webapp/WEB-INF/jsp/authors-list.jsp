<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Authors</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/styles.css">
</head>
<body>
<div class="navbar">
    <a href="<%=request.getContextPath()%>/">Home</a>
    <a href="<%=request.getContextPath()%>/authors">Authors</a>
    <a href="<%=request.getContextPath()%>/books">Books</a>
</div>

<h1>Authors</h1>
<a class="btn btn-primary" href="<%=request.getContextPath()%>/authors/new">Add Author</a>

<table class="table">
    <thead>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Email</th>
        <th>Biography</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${authors}" var="author">
        <tr>
            <td>${author.id}</td>
            <td>${author.name}</td>
            <td>${author.email}</td>
            <td>${author.biography}</td>
            <td>
                <a class="btn btn-secondary"
                   href="<%=request.getContextPath()%>/authors/${author.id}/edit">Edit</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>

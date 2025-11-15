<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Books</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/styles.css">
</head>
<body>
<div class="navbar">
    <a href="<%=request.getContextPath()%>/">Home</a>
    <a href="<%=request.getContextPath()%>/authors">Authors</a>
    <a href="<%=request.getContextPath()%>/books">Books</a>
</div>

<h1>Books</h1>

<form method="get" action="<%=request.getContextPath()%>/books">
    <label>Filter by Author Name:
        <input type="text" name="authorName" value="${authorName}"/>
    </label>
    <button class="btn btn-secondary" type="submit">Search</button>
    <a class="btn btn-secondary" href="<%=request.getContextPath()%>/books">Clear</a>
</form>

<a class="btn btn-primary" href="<%=request.getContextPath()%>/books/new">Add Book</a>

<h2>Book List</h2>
<table class="table">
    <thead>
    <tr>
        <th>ID</th>
        <th>Title</th>
        <th>ISBN</th>
        <th>Price</th>
        <th>Published</th>
        <th>Author</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${books}" var="book">
        <tr>
            <td>${book.id}</td>
            <td>${book.title}</td>
            <td>${book.isbn}</td>
            <td>${book.price}</td>
            <td>${book.publishedDate}</td>
            <td>${book.author.name}</td>
            <td>
                <a class="btn btn-secondary"
                   href="<%=request.getContextPath()%>/books/${book.id}/edit">Edit</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<h2>Book–Author Join (Custom Query)</h2>
<table class="table">
    <thead>
    <tr>
        <th>Book Title</th>
        <th>Author Name</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${bookAuthorPairs}" var="pair">
        <tr>
            <td>${pair.title}</td>
            <td>${pair.authorName}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>

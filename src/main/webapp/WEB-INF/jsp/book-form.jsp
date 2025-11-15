<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
    <title>${formTitle}</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/styles.css">
</head>
<body>
<div class="navbar">
    <a href="<%=request.getContextPath()%>/">Home</a>
    <a href="<%=request.getContextPath()%>/authors">Authors</a>
    <a href="<%=request.getContextPath()%>/books">Books</a>
</div>

<h1>${formTitle}</h1>

<c:if test="${not empty errorMessage}">
    <div class="error">${errorMessage}</div>
</c:if>

<c:url var="formAction" value="/books"/>
<c:if test="${book.id != null}">
    <c:url var="formAction" value="/books/${book.id}"/>
</c:if>

<form:form method="post" modelAttribute="book" action="${formAction}">
    <table>
        <tr>
            <td>Title:</td>
            <td>
                <form:input path="title"/>
                <form:errors path="title" cssClass="error"/>
            </td>
        </tr>
        <tr>
            <td>ISBN:</td>
            <td>
                <form:input path="isbn"/>
                <form:errors path="isbn" cssClass="error"/>
            </td>
        </tr>
        <tr>
            <td>Price:</td>
            <td>
                <form:input path="price"/>
                <form:errors path="price" cssClass="error"/>
            </td>
        </tr>
        <tr>
            <td>Published Date:</td>
            <td>
                <input type="date" name="publishedDateStr"
                       value="${book.publishedDate}"/>
            </td>
        </tr>
        <tr>
            <td>Author:</td>
            <td>
                <select name="authorId">
                    <c:forEach items="${authors}" var="author">
                        <option value="${author.id}"
                            <c:if test="${book.author != null && book.author.id == author.id}">selected</c:if>>
                            ${author.name}
                        </option>
                    </c:forEach>
                </select>
                <form:errors path="author" cssClass="error"/>
            </td>
        </tr>
        <tr>
            <td colspan="2">
                <button class="btn btn-primary" type="submit">Save</button>
                <a class="btn btn-secondary" href="<%=request.getContextPath()%>/books">Cancel</a>
            </td>
        </tr>
    </table>
</form:form>

</body>
</html>

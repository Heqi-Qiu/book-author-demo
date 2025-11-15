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

<c:url var="formAction" value="/authors"/>
<c:if test="${author.id != null}">
    <c:url var="formAction" value="/authors/${author.id}"/>
</c:if>

<form:form method="post" modelAttribute="author" action="${formAction}">
    <table>
        <tr>
            <td>Name:</td>
            <td>
                <form:input path="name"/>
                <form:errors path="name" cssClass="error"/>
            </td>
        </tr>
        <tr>
            <td>Email:</td>
            <td>
                <form:input path="email"/>
                <form:errors path="email" cssClass="error"/>
            </td>
        </tr>
        <tr>
            <td>Biography:</td>
            <td>
                <form:textarea path="biography" rows="4" cols="40"/>
            </td>
        </tr>
        <tr>
            <td colspan="2">
                <button class="btn btn-primary" type="submit">Save</button>
                <a class="btn btn-secondary" href="<%=request.getContextPath()%>/authors">Cancel</a>
            </td>
        </tr>
    </table>
</form:form>

</body>
</html>

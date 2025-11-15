<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Library Home</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/resources/css/styles.css">
</head>
<body>
<div class="navbar">
    <a href="<%=request.getContextPath()%>/">Home</a>
    <a href="<%=request.getContextPath()%>/authors">Authors</a>
    <a href="<%=request.getContextPath()%>/books">Books</a>
</div>

<h1>Library Management</h1>
<p>Use the navigation bar to manage Authors and Books.</p>
</body>
</html>

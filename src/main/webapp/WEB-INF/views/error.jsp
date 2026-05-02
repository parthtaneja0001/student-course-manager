<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<header>
    <h1>Student Course Manager</h1>
    <nav>
        <a href="/">Home</a>
        <a href="/courses">Courses</a>
        <a href="/students">Students</a>
        <a href="/students/joined">Enrollment View</a>
    </nav>
</header>
<div class="container narrow">
    <h2>Something went wrong</h2>
    <div class="error">${message}</div>
    <c:if test="${not empty detail}">
        <p class="note">${detail}</p>
    </c:if>
    <div class="actions" style="margin-top:18px;">
        <a href="/" class="btn">Go Home</a>
    </div>
</div>
</body>
</html>

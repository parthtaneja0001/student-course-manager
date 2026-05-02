<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Courses</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<header>
    <h1>Student Course Manager</h1>
    <nav>
        <a href="/">Home</a>
        <a href="/courses" class="active">Courses</a>
        <a href="/students">Students</a>
        <a href="/students/joined">Enrollment View</a>
    </nav>
</header>
<div class="container">
    <h2>All Courses</h2>
    <p class="subtitle">List of all courses currently in the database.</p>
    <div class="actions">
        <a href="/courses/new" class="btn">+ Add Course</a>
        <a href="/" class="btn ghost">Back to Home</a>
    </div>
    <c:choose>
        <c:when test="${empty courses}">
            <p class="note">No courses yet. Click "Add Course" to create one.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Code</th>
                    <th>Name</th>
                    <th>Credits</th>
                    <th>Department</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="c" items="${courses}">
                    <tr>
                        <td>${c.code}</td>
                        <td>${c.name}</td>
                        <td>${c.credits}</td>
                        <td>${c.department}</td>
                        <td><a href="/courses/edit/${c.id}" class="btn small">Edit</a></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>

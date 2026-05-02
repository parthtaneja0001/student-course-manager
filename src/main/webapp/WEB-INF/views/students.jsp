<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Students</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<header>
    <h1>Student Course Manager</h1>
    <nav>
        <a href="/">Home</a>
        <a href="/courses">Courses</a>
        <a href="/students" class="active">Students</a>
        <a href="/students/joined">Enrollment View</a>
    </nav>
</header>
<div class="container">
    <h2>All Students</h2>
    <p class="subtitle">List of all students with their assigned course.</p>
    <div class="actions">
        <a href="/students/new" class="btn">+ Add Student</a>
        <a href="/students/joined" class="btn alt">Enrollment View</a>
        <a href="/" class="btn ghost">Back to Home</a>
    </div>
    <c:choose>
        <c:when test="${empty students}">
            <p class="note">No students yet. Click "Add Student" to create one.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Roll No.</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Year</th>
                    <th>Course</th>
                    <th>Action</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="s" items="${students}">
                    <tr>
                        <td>${s.rollNumber}</td>
                        <td>${s.name}</td>
                        <td>${s.email}</td>
                        <td>${s.year}</td>
                        <td>${s.course.code} - ${s.course.name}</td>
                        <td><a href="/students/edit/${s.id}" class="btn small">Edit</a></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>

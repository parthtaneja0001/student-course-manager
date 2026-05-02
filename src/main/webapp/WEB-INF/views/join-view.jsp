<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Enrollment View</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<header>
    <h1>Student Course Manager</h1>
    <nav>
        <a href="/">Home</a>
        <a href="/courses">Courses</a>
        <a href="/students">Students</a>
        <a href="/students/joined" class="active">Enrollment View</a>
    </nav>
</header>
<div class="container">
    <h2>Enrollment View (Inner Join)</h2>
    <p class="subtitle">The data below is fetched using a JPQL inner join between the Student and Course tables.</p>
    <div class="actions">
        <a href="/students" class="btn ghost">Back to Students</a>
        <a href="/" class="btn ghost">Back to Home</a>
    </div>
    <c:choose>
        <c:when test="${empty rows}">
            <p class="note">No enrolled students yet.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>Roll No.</th>
                    <th>Student Name</th>
                    <th>Email</th>
                    <th>Year</th>
                    <th>Course Code</th>
                    <th>Course Name</th>
                    <th>Department</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="r" items="${rows}">
                    <tr>
                        <td>${r.rollNumber}</td>
                        <td>${r.studentName}</td>
                        <td>${r.email}</td>
                        <td>${r.year}</td>
                        <td>${r.courseCode}</td>
                        <td>${r.courseName}</td>
                        <td>${r.department}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>

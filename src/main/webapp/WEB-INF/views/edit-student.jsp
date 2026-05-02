<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Student</title>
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
<div class="container narrow">
    <h2>Edit Student</h2>
    <p class="subtitle">Update the student details or change their assigned course.</p>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>
    <form:form modelAttribute="student" action="/students/update/${student.id}" method="post">
        <div class="field">
            <label>Roll Number</label>
            <form:input path="rollNumber"/>
            <form:errors path="rollNumber" cssClass="error-text"/>
        </div>
        <div class="field">
            <label>Name</label>
            <form:input path="name"/>
            <form:errors path="name" cssClass="error-text"/>
        </div>
        <div class="field">
            <label>Email</label>
            <form:input path="email" type="email"/>
            <form:errors path="email" cssClass="error-text"/>
        </div>
        <div class="field">
            <label>Year of Study</label>
            <form:input path="year" type="number" min="1" max="5"/>
        </div>
        <div class="field">
            <label>Course</label>
            <select name="courseId" required>
                <c:forEach var="c" items="${courses}">
                    <option value="${c.id}" ${c.id == student.course.id ? 'selected' : ''}>${c.code} - ${c.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="actions">
            <button type="submit" class="btn">Update</button>
            <a href="/students" class="btn ghost">Cancel</a>
        </div>
    </form:form>
</div>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Course</title>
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
<div class="container narrow">
    <h2>Add New Course</h2>
    <p class="subtitle">Fill in the details below to create a new course.</p>
    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>
    <form:form modelAttribute="course" action="/courses/save" method="post">
        <div class="field">
            <label>Course Code</label>
            <form:input path="code" placeholder="e.g. CS101"/>
            <form:errors path="code" cssClass="error-text"/>
        </div>
        <div class="field">
            <label>Course Name</label>
            <form:input path="name" placeholder="e.g. Intro to Programming"/>
            <form:errors path="name" cssClass="error-text"/>
        </div>
        <div class="field">
            <label>Credits</label>
            <form:input path="credits" type="number" min="1" max="10"/>
            <form:errors path="credits" cssClass="error-text"/>
        </div>
        <div class="field">
            <label>Department</label>
            <form:input path="department" placeholder="e.g. Computer Science"/>
        </div>
        <div class="actions">
            <button type="submit" class="btn">Save</button>
            <a href="/courses" class="btn ghost">Cancel</a>
        </div>
    </form:form>
</div>
</body>
</html>

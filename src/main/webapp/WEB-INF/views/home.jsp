<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Course Manager</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
<header>
    <h1>Student Course Manager</h1>
    <nav>
        <a href="/" class="active">Home</a>
        <a href="/courses">Courses</a>
        <a href="/students">Students</a>
        <a href="/students/joined">Enrollment View</a>
    </nav>
</header>
<div class="container">
    <h2>Welcome</h2>
    <p class="subtitle">A small Spring Boot project to manage student and course records. Use the cards below to jump to any screen.</p>
    <div class="home-cards">
        <div class="card">
            <h3>Courses</h3>
            <p>Add, view and update the list of courses offered.</p>
            <a href="/courses" class="btn">Open</a>
        </div>
        <div class="card">
            <h3>Students</h3>
            <p>Add, view and update student records and their assigned course.</p>
            <a href="/students" class="btn">Open</a>
        </div>
        <div class="card">
            <h3>Enrollment View</h3>
            <p>Inner join view that shows each student along with their course.</p>
            <a href="/students/joined" class="btn alt">Open</a>
        </div>
    </div>
</div>
</body>
</html>

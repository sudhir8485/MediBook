<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Patients - MediBook</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    <div class="brand">&#128203; MediBook</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/admin/doctors">Doctors</a>
        <a href="${pageContext.request.contextPath}/admin/appointments">Appointments</a>
        <a href="${pageContext.request.contextPath}/admin/patients">Patients</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>

<div class="container">

    <p class="page-title">All Registered Patients</p>

    <div class="card">
        <c:choose>
            <c:when test="${empty patients}">
                <p class="empty-msg">No patients registered yet.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Role</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="p" items="${patients}" varStatus="s">
                            <tr>
                                <td>${s.count}</td>
                                <td>${p.name}</td>
                                <td>${p.email}</td>
                                <td><span class="badge badge-confirmed">${p.role}</span></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>

</div>
</body>
</html>

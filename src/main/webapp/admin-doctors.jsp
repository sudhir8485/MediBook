<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Doctors - MediBook</title>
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

    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:20px;">
        <p class="page-title" style="margin:0;">All Doctors</p>
        <a href="${pageContext.request.contextPath}/admin/add-doctor" class="btn btn-primary">+ Add Doctor</a>
    </div>

    <% if ("added".equals(request.getParameter("success"))) { %>
        <div class="alert alert-success">&#10003; Doctor added successfully!</div>
    <% } %>

    <div class="card">
        <c:choose>
            <c:when test="${empty doctors}">
                <p class="empty-msg">No doctors added yet. <a href="${pageContext.request.contextPath}/admin/add-doctor">Add one now.</a></p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Name</th>
                            <th>Specialization</th>
                            <th>Qualification</th>
                            <th>Experience</th>
                            <th>Phone</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="doc" items="${doctors}" varStatus="s">
                            <tr>
                                <td>${s.count}</td>
                                <td>Dr. ${doc.name}</td>
                                <td>${doc.specialization}</td>
                                <td>${doc.qualification != null ? doc.qualification : '-'}</td>
                                <td>${doc.experience} yrs</td>
                                <td>${doc.phone != null ? doc.phone : '-'}</td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/admin/delete-doctor?id=${doc.id}"
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('Delete Dr. ${doc.name}?')">
                                       Delete
                                    </a>
                                </td>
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

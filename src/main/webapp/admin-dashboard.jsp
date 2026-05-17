<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard - MediBook</title>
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

    <p class="page-title">Admin Dashboard</p>

    <!-- Stats -->
    <div class="stats">
        <div class="stat-box">
            <div class="number">${totalDoctors}</div>
            <div class="label">Total Doctors</div>
        </div>
        <div class="stat-box green">
            <div class="number">${totalPatients}</div>
            <div class="label">Total Patients</div>
        </div>
        <div class="stat-box">
            <div class="number">${totalAppointments}</div>
            <div class="label">Total Appointments</div>
        </div>
        <div class="stat-box orange">
            <div class="number">${pendingCount}</div>
            <div class="label">Pending</div>
        </div>
        <div class="stat-box green">
            <div class="number">${confirmedCount}</div>
            <div class="label">Confirmed</div>
        </div>
        <div class="stat-box red">
            <div class="number">${cancelledCount}</div>
            <div class="label">Cancelled</div>
        </div>
    </div>

    <!-- Quick Actions -->
    <div class="card">
        <h2>Quick Actions</h2>
        <div style="display:flex; gap:12px; flex-wrap:wrap;">
            <a href="${pageContext.request.contextPath}/admin/add-doctor"  class="btn btn-primary">+ Add Doctor</a>
            <a href="${pageContext.request.contextPath}/admin/doctors"      class="btn btn-warning">View All Doctors</a>
            <a href="${pageContext.request.contextPath}/admin/appointments" class="btn btn-success">View All Appointments</a>
            <a href="${pageContext.request.contextPath}/admin/patients"     class="btn btn-warning">View All Patients</a>
        </div>
    </div>

</div>
</body>
</html>

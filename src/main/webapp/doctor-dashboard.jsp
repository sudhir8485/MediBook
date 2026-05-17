<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Doctor Dashboard - MediBook</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    <div class="brand">&#128203; MediBook</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/doctor/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/doctor/slots">Manage Slots</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>

<div class="container">

    <p class="page-title">Welcome, Dr. ${sessionScope.userName} &#128075;</p>

    <c:if test="${doctor == null}">
        <div class="alert alert-error">
            Your doctor profile is not set up yet. Please contact Admin.
        </div>
    </c:if>
    
    <c:if test="${param.success == 'confirmed'}">
    <div class="alert alert-success">&#10003; Appointment confirmed successfully!</div>
</c:if>

    <c:if test="${doctor != null}">
        <!-- Doctor info card -->
        <div class="card">
            <h2>My Profile</h2>
            <p><strong>Specialization:</strong> ${doctor.specialization}</p>
            <p><strong>Qualification:</strong> ${doctor.qualification}</p>
            <p><strong>Experience:</strong> ${doctor.experience} years</p>
            <p><strong>Phone:</strong> ${doctor.phone}</p>
            <div class="mt-10">
                <a href="${pageContext.request.contextPath}/doctor/slots" class="btn btn-primary btn-sm">
                    Manage My Time Slots
                </a>
            </div>
        </div>
    </c:if>

    <!-- Appointments -->
    <div class="card">
        <h2>My Appointments</h2>
        <c:choose>
            <c:when test="${empty appointments}">
                <p class="empty-msg">No appointments yet.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Patient</th>
                            <th>Date</th>
                            <th>Time Slot</th>
                            <th>Notes</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="apt" items="${appointments}" varStatus="s">
                            <tr>
                                <td>${s.count}</td>
                                <td>${apt.patientName}</td>
                                <td>${apt.appointmentDate}</td>
                                <td>${apt.slotTime}</td>
                                <td>${apt.notes != null ? apt.notes : '-'}</td>
                                <td>

    <c:choose>

        <c:when test="${apt.status == 'PENDING'}">
            <span class="badge badge-pending">
                ${apt.status}
            </span>
        </c:when>

        <c:when test="${apt.status == 'CONFIRMED'}">
            <span class="badge badge-confirmed">
                ${apt.status}
            </span>
        </c:when>

        <c:otherwise>
            <span class="badge badge-cancelled">
                ${apt.status}
            </span>
        </c:otherwise>

    </c:choose>

</td>
                                <td>
                                    <c:if test="${apt.status == 'PENDING'}">
                                        <a href="${pageContext.request.contextPath}/doctor/confirm-appointment?id=${apt.id}"
                                           class="btn btn-success btn-sm">
                                           Confirm
                                        </a>
                                    </c:if>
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

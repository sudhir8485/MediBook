<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Patient Dashboard - MediBook</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="navbar">
    <div class="brand">&#128203; MediBook</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/patient/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/patient/doctors">Find Doctors</a>
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</div>

<div class="container">

    <p class="page-title">Welcome, ${sessionScope.userName} &#128075;</p>

<% if ("booked".equals(request.getParameter("success"))) { %>
    <div class="alert alert-success">&#10003; Appointment booked successfully!</div>
<% } %>

<%-- ADD THIS RIGHT HERE --%>
<% if ("cancelled".equals(request.getParameter("success"))) { %>
    <div class="alert alert-error">&#10007; Appointment cancelled successfully.</div>
<% } %>

<div class="card">   <%-- this line is already there, just for reference --%>
    <div class="card">
        <h2>My Appointments</h2>

        <c:choose>
            <c:when test="${empty appointments}">
                <p class="empty-msg">No appointments yet. <a href="${pageContext.request.contextPath}/patient/doctors">Book one now!</a></p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Doctor</th>
                            <th>Date</th>
                            <th>Time Slot</th>
                            <th>Status</th>
                            <th>Notes</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="apt" items="${appointments}" varStatus="s">
                            <tr>
                                <td>${s.count}</td>
                                <td>Dr. ${apt.doctorName}</td>
                                <td>${apt.appointmentDate}</td>
                                <td>${apt.slotTime}</td>
                                <td>
                                    <c:set var="badgeClass" value="badge-cancelled"/>
									<c:if test="${apt.status == 'PENDING'}"><c:set var="badgeClass" value="badge-pending"/></c:if>
									<c:if test="${apt.status == 'CONFIRMED'}"><c:set var="badgeClass" value="badge-confirmed"/></c:if>
									
									<span class="badge ${badgeClass}">${apt.status}</span>
                                </td>
                                <td>${apt.notes != null ? apt.notes : '-'}</td>
                                <td>
                                    <c:if test="${apt.status != 'CANCELLED'}">
                                        <a href="${pageContext.request.contextPath}/booking/cancel?id=${apt.id}"
                                           class="btn btn-danger btn-sm"
                                           onclick="return confirm('Cancel this appointment?')">
                                           Cancel
                                        </a>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>

        <div class="mt-20">
            <a href="${pageContext.request.contextPath}/patient/doctors" class="btn btn-primary">
                + Book New Appointment
            </a>
        </div>
    </div>

</div>
</body>
</html>

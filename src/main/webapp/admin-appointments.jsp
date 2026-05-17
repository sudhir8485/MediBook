<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Appointments - MediBook</title>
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

    <p class="page-title">All Appointments</p>

    <div class="card">
        <c:choose>
            <c:when test="${empty appointments}">
                <p class="empty-msg">No appointments found.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Patient</th>
                            <th>Doctor</th>
                            <th>Date</th>
                            <th>Time</th>
                            <th>Notes</th>
                            <th>Status</th>
                            <th>Update Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="apt" items="${appointments}" varStatus="s">
                            <tr>
                                <td>${s.count}</td>
                                <td>${apt.patientName}</td>
                                <td>Dr. ${apt.doctorName}</td>
                                <td>${apt.appointmentDate}</td>
                                <td>${apt.slotTime}</td>
                                <td>${apt.notes != null ? apt.notes : '-'}</td>
                                <td>
                                    <c:set var="badgeClass" value="badge-cancelled"/>
									<c:if test="${apt.status == 'PENDING'}"><c:set var="badgeClass" value="badge-pending"/></c:if>
									<c:if test="${apt.status == 'CONFIRMED'}"><c:set var="badgeClass" value="badge-confirmed"/></c:if>
									
									<span class="badge ${badgeClass}">${apt.status}</span>
                                </td>
                                <td>
                                    <form action="${pageContext.request.contextPath}/admin/update-appointment"
                                          method="post" style="display:flex; gap:6px;">
                                        <input type="hidden" name="id" value="${apt.id}" />
                                        <select name="status" style="padding:4px 8px; border-radius:4px; border:1px solid #ddd; font-size:13px;">
                                            <option value="PENDING"   ${apt.status == 'PENDING'   ? 'selected' : ''}>PENDING</option>
                                            <option value="CONFIRMED" ${apt.status == 'CONFIRMED' ? 'selected' : ''}>CONFIRMED</option>
                                            <option value="CANCELLED" ${apt.status == 'CANCELLED' ? 'selected' : ''}>CANCELLED</option>
                                        </select>
                                        <button type="submit" class="btn btn-primary btn-sm">Update</button>
                                    </form>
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

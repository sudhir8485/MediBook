<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Find Doctors - MediBook</title>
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

    <p class="page-title">Find a Doctor</p>

    <!-- Filter by specialization -->
    <div class="card">
        <form action="${pageContext.request.contextPath}/patient/doctors" method="get"
              style="display:flex; gap:12px; align-items:flex-end; flex-wrap:wrap;">
            <div class="form-group" style="margin:0; min-width:220px;">
                <label>Filter by Specialization</label>
                <select name="specialization">
                    <option value="">All Specializations</option>
                    <c:forEach var="spec" items="${specializations}">
                        <option value="${spec}" ${spec == selectedSpec ? 'selected' : ''}>${spec}</option>
                    </c:forEach>
                </select>
            </div>
            <button type="submit" class="btn btn-primary">Filter</button>
            <a href="${pageContext.request.contextPath}/patient/doctors" class="btn btn-warning">Clear</a>
        </form>
    </div>

    <!-- Doctor cards -->
    <c:choose>
        <c:when test="${empty doctors}">
            <p class="empty-msg">No doctors found for the selected specialization.</p>
        </c:when>
        <c:otherwise>
            <div class="doctor-grid">
                <c:forEach var="doc" items="${doctors}">
                    <div class="doctor-card">
                        <h3>Dr. ${doc.name}</h3>
                        <p>&#127973; ${doc.specialization}</p>
                        <p>&#127891; ${doc.qualification != null ? doc.qualification : 'N/A'}</p>
                        <p>&#128197; ${doc.experience} years experience</p>
                        <p>&#128222; ${doc.phone != null ? doc.phone : 'N/A'}</p>
                        <div class="actions">
                            <a href="${pageContext.request.contextPath}/booking/book?doctorId=${doc.id}"
                               class="btn btn-primary btn-sm">
                               Book Appointment
                            </a>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:otherwise>
    </c:choose>

</div>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.time.LocalDate" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Appointment - MediBook</title>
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

    <p class="page-title">Book Appointment</p>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error">${error}</div>
    <% } %>

    <div class="card">
        <h2>Dr. ${doctor.name} &mdash; ${doctor.specialization}</h2>
        <p style="color:#666; margin-bottom:20px;">
            ${doctor.qualification} &nbsp;|&nbsp; ${doctor.experience} years experience
        </p>

        <!-- Step 1: Pick a date -->
        <form action="${pageContext.request.contextPath}/booking/book" method="get"
              style="display:flex; gap:12px; align-items:flex-end; margin-bottom:24px;">
            <input type="hidden" name="doctorId" value="${doctor.id}" />
            <div class="form-group" style="margin:0;">
                <label>Select Date</label>
                <input type="date" name="date" value="${selectedDate}"
                       min="<%= java.time.LocalDate.now() %>" required />
            </div>
            <button type="submit" class="btn btn-primary">Check Slots</button>
        </form>

        <!-- Step 2: Pick a slot and confirm -->
        <c:if test="${not empty selectedDate}">
            <c:choose>
                <c:when test="${empty availableSlots}">
                    <div class="alert alert-error">
                        No available slots for ${selectedDate}. Please select another date or ask the doctor to add slots.
                    </div>
                </c:when>
                <c:otherwise>
                    <form action="${pageContext.request.contextPath}/booking/confirm" method="post">
                        <input type="hidden" name="doctorId" value="${doctor.id}" />
                        <input type="hidden" name="date" value="${selectedDate}" />
                        <input type="hidden" name="slotId" id="selectedSlotId" value="" />

                        <div class="form-group">
                            <label>Available Time Slots for ${selectedDate}</label>
                            <div class="slot-grid">
                                <c:forEach var="slot" items="${availableSlots}">
                                    <button type="button" class="slot-btn"
                                            onclick="selectSlot(${slot.id}, this)">
                                        ${slot.slotTime}
                                    </button>
                                </c:forEach>
                            </div>
                        </div>

                        <div class="form-group">
                            <label>Notes / Reason for Visit (optional)</label>
                            <textarea name="notes" rows="3"
                                      placeholder="Describe your symptoms or reason for visit..."></textarea>
                        </div>

                        <button type="submit" class="btn btn-success" id="confirmBtn" disabled>
                            Confirm Appointment
                        </button>
                    </form>
                </c:otherwise>
            </c:choose>
        </c:if>

    </div>

</div>

<script>
function selectSlot(slotId, btn) {
    // Remove selected from all
    document.querySelectorAll('.slot-btn').forEach(b => b.classList.remove('selected'));
    // Select this one
    btn.classList.add('selected');
    document.getElementById('selectedSlotId').value = slotId;
    document.getElementById('confirmBtn').removeAttribute('disabled');
}
</script>

</body>
</html>

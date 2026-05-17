<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.time.LocalDate" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Slots - MediBook</title>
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

    <p class="page-title">Manage Time Slots</p>

    <div class="card">
        <h2>Select Date</h2>
        <form action="${pageContext.request.contextPath}/doctor/slots" method="get"
              style="display:flex; gap:12px; align-items:flex-end;">
            <div class="form-group" style="margin:0;">
                <label>Date</label>
                <input type="date" name="date" value="${selectedDate}"
                       min="<%= java.time.LocalDate.now() %>" required />
            </div>
            <button type="submit" class="btn btn-primary">View Slots</button>
        </form>
    </div>

    <c:if test="${not empty selectedDate}">

        <!-- Add new slot -->
        <div class="card">
            <h2>Add New Slot for ${selectedDate}</h2>
            <form action="${pageContext.request.contextPath}/doctor/add-slot" method="post"
                  style="display:flex; gap:12px; align-items:flex-end; flex-wrap:wrap;">
                <input type="hidden" name="date" value="${selectedDate}" />
                <div class="form-group" style="margin:0;">
                    <label>Time Slot</label>
                    <select name="slotTime" required>
                        <option value="">-- Select Time --</option>
                        <option value="09:00 AM">09:00 AM</option>
                        <option value="09:30 AM">09:30 AM</option>
                        <option value="10:00 AM">10:00 AM</option>
                        <option value="10:30 AM">10:30 AM</option>
                        <option value="11:00 AM">11:00 AM</option>
                        <option value="11:30 AM">11:30 AM</option>
                        <option value="12:00 PM">12:00 PM</option>
                        <option value="02:00 PM">02:00 PM</option>
                        <option value="02:30 PM">02:30 PM</option>
                        <option value="03:00 PM">03:00 PM</option>
                        <option value="03:30 PM">03:30 PM</option>
                        <option value="04:00 PM">04:00 PM</option>
                        <option value="04:30 PM">04:30 PM</option>
                        <option value="05:00 PM">05:00 PM</option>
                    </select>
                </div>
                <button type="submit" class="btn btn-success">+ Add Slot</button>
            </form>
        </div>

        <!-- Existing slots -->
        <div class="card">
            <h2>Slots for ${selectedDate}</h2>
            <c:choose>
                <c:when test="${empty slots}">
                    <p class="empty-msg">No slots added yet for this date.</p>
                </c:when>
                <c:otherwise>
                    <table>
                        <thead>
                            <tr>
                                <th>#</th>
                                <th>Time Slot</th>
                                <th>Status</th>
                                <th>Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="slot" items="${slots}" varStatus="s">
                                <tr>
                                    <td>${s.count}</td>
                                    <td>${slot.slotTime}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${slot.booked}">
                                                <span class="badge badge-confirmed">Booked</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge badge-pending">Available</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <c:if test="${!slot.booked}">
                                            <form action="${pageContext.request.contextPath}/doctor/delete-slot"
                                                  method="post" style="display:inline;">
                                                <input type="hidden" name="slotId" value="${slot.id}" />
                                                <input type="hidden" name="date" value="${selectedDate}" />
                                                <button type="submit" class="btn btn-danger btn-sm"
                                                        onclick="return confirm('Delete this slot?')">
                                                    Delete
                                                </button>
                                            </form>
                                        </c:if>
                                        <c:if test="${slot.booked}">
                                            <span style="color:#aaa; font-size:13px;">Cannot delete</span>
                                        </c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:otherwise>
            </c:choose>
        </div>

    </c:if>

</div>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Doctor - MediBook</title>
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
    <p class="page-title">Add New Doctor</p>

    <div class="card">
        <h2>Doctor Details</h2>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error">${error}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/admin/save-doctor" method="post">

            <div class="form-group">
                <label>Full Name *</label>
                <input type="text" name="name" placeholder="Doctor's full name" required />
            </div>

            <div class="form-group">
                <label>Login Email *</label>
                <input type="email" name="email" placeholder="Email for doctor login" required />
            </div>

            <div class="form-group">
                <label>Login Password *</label>
                <input type="password" name="password" placeholder="Set a password for doctor" required />
            </div>

            <div class="form-group">
                <label>Specialization *</label>
                <select name="specialization" required>
                    <option value="">-- Select Specialization --</option>
                    <option value="General Physician">General Physician</option>
                    <option value="Cardiologist">Cardiologist</option>
                    <option value="Dermatologist">Dermatologist</option>
                    <option value="Orthopedic">Orthopedic</option>
                    <option value="Pediatrician">Pediatrician</option>
                    <option value="Gynecologist">Gynecologist</option>
                    <option value="Neurologist">Neurologist</option>
                    <option value="Psychiatrist">Psychiatrist</option>
                    <option value="ENT Specialist">ENT Specialist</option>
                    <option value="Ophthalmologist">Ophthalmologist</option>
                    <option value="Dentist">Dentist</option>
                    <option value="Urologist">Urologist</option>
                </select>
            </div>

            <div class="form-group">
                <label>Qualification</label>
                <input type="text" name="qualification" placeholder="e.g. MBBS, MD" />
            </div>

            <div class="form-group">
                <label>Years of Experience</label>
                <input type="number" name="experience" min="0" max="60" placeholder="e.g. 5" />
            </div>

            <div class="form-group">
                <label>Phone Number</label>
                <input type="text" name="phone" placeholder="e.g. 9876543210" />
            </div>

            <div style="display:flex; gap:12px; margin-top:10px;">
                <button type="submit" class="btn btn-success">Save Doctor</button>
                <a href="${pageContext.request.contextPath}/admin/doctors" class="btn btn-warning">Cancel</a>
            </div>

        </form>
    </div>
</div>
</body>
</html>

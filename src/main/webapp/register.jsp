<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Doctor Appointment System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-wrapper">
    <div class="auth-box">
        <h1>&#128203; MediBook</h1>
        <p class="subtitle">Create your account</p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error">${error}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="name" placeholder="Enter your full name" required />
            </div>
            <div class="form-group">
                <label>Email Address</label>
                <input type="email" name="email" placeholder="Enter your email" required />
            </div>
            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" placeholder="Create a password" required />
            </div>
            <div class="form-group">
                <label>Register As</label>
                <select name="role" required>
                    <option value="">-- Select Role --</option>
                    <option value="PATIENT">Patient</option>
                </select>
            </div>
            <button type="submit" class="btn btn-primary" style="width:100%; margin-top:8px;">
                Register
            </button>
        </form>

        <div class="auth-link">
            Already have an account? <a href="${pageContext.request.contextPath}/login">Login here</a>
        </div>
    </div>
</div>
</body>
</html>

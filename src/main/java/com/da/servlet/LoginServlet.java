package com.da.servlet;

import com.da.dao.DoctorDAO;
import com.da.dao.UserDAO;
import com.da.entity.Doctor;
import com.da.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();

    // Show login page
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // If already logged in, redirect to dashboard
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("userId") != null) {
            redirectToDashboard(session, resp, req);
            return;
        }
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }

    // Handle login form submission
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email    = req.getParameter("email")    != null ? req.getParameter("email").trim()    : "";
        String password = req.getParameter("password") != null ? req.getParameter("password").trim() : "";

        if (email.isEmpty() || password.isEmpty()) {
            req.setAttribute("error", "Email and password are required.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }
        
        
     // Create default admin if not exists
        if (!userDAO.emailExists("admin@gmail.com")) {

            User admin = new User();

            admin.setName("Admin");
            admin.setEmail("admin@gmail.com");
            admin.setPassword("admin");
            admin.setRole("ADMIN");

            userDAO.save(admin);

            System.out.println("Default Admin Created");
        }

        User user = userDAO.findByEmailAndPassword(email, password);
        

        if (user == null) {
            req.setAttribute("error", "Invalid email or password.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        // Create session and store user details
        HttpSession session = req.getSession();
        session.setAttribute("userId",   user.getId());
        session.setAttribute("userName", user.getName());
        session.setAttribute("userEmail", user.getEmail());
        session.setAttribute("userRole", user.getRole());

        // If doctor, also store doctorId in session for easy access
        if ("DOCTOR".equals(user.getRole())) {
            Doctor doctor = doctorDAO.findByUserId(user.getId());
            if (doctor != null) {
                session.setAttribute("doctorId", doctor.getId());
            }
        }

        redirectToDashboard(session, resp, req);
    }

    private void redirectToDashboard(HttpSession session, HttpServletResponse resp,
                                     HttpServletRequest req) throws IOException {
        String role = (String) session.getAttribute("userRole");
        String ctx  = req.getContextPath();

        if ("ADMIN".equals(role)) {
            resp.sendRedirect(ctx + "/admin/dashboard");
        } else if ("DOCTOR".equals(role)) {
            resp.sendRedirect(ctx + "/doctor/dashboard");
        } else {
            resp.sendRedirect(ctx + "/patient/dashboard");
        }
    }
}

package com.da.servlet;

import com.da.dao.AppointmentDAO;
import com.da.dao.DoctorDAO;
import com.da.dao.UserDAO;
import com.da.entity.Appointment;
import com.da.entity.Doctor;
import com.da.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();
    private DoctorDAO doctorDAO = new DoctorDAO();
    private AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session check - only ADMIN allowed
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        if (!"ADMIN".equals(session.getAttribute("userRole"))) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String path = req.getPathInfo();
        if (path == null) path = "/dashboard";

        switch (path) {

            case "/dashboard": {
                long totalAppointments  = appointmentDAO.countAll();
                long pendingCount       = appointmentDAO.countByStatus("PENDING");
                long confirmedCount     = appointmentDAO.countByStatus("CONFIRMED");
                long cancelledCount     = appointmentDAO.countByStatus("CANCELLED");
                List<Doctor> allDoctors   = doctorDAO.findAll();
                List<User>   allPatients  = userDAO.findByRole("PATIENT");
                long totalDoctors         = allDoctors  != null ? allDoctors.size()  : 0;
                long totalPatients        = allPatients != null ? allPatients.size() : 0;

                req.setAttribute("totalAppointments", totalAppointments);
                req.setAttribute("pendingCount",      pendingCount);
                req.setAttribute("confirmedCount",    confirmedCount);
                req.setAttribute("cancelledCount",    cancelledCount);
                req.setAttribute("totalDoctors",      totalDoctors);
                req.setAttribute("totalPatients",     totalPatients);
                req.getRequestDispatcher("/admin-dashboard.jsp").forward(req, resp);
                break;
            }

            case "/doctors": {
                List<Doctor> doctors = doctorDAO.findAll();
                req.setAttribute("doctors", doctors);
                req.getRequestDispatcher("/admin-doctors.jsp").forward(req, resp);
                break;
            }

            case "/add-doctor": {
                req.getRequestDispatcher("/admin-add-doctor.jsp").forward(req, resp);
                break;
            }

            case "/appointments": {
                List<Appointment> appointments = appointmentDAO.findAll();
                req.setAttribute("appointments", appointments);
                req.getRequestDispatcher("/admin-appointments.jsp").forward(req, resp);
                break;
            }

            case "/patients": {
                List<User> patients = userDAO.findByRole("PATIENT");
                req.setAttribute("patients", patients);
                req.getRequestDispatcher("/admin-patients.jsp").forward(req, resp);
                break;
            }

            case "/delete-doctor": {
                String idStr = req.getParameter("id");
                if (idStr != null) {
                    int doctorId = Integer.parseInt(idStr);
                    doctorDAO.delete(doctorId);
                }
                resp.sendRedirect(req.getContextPath() + "/admin/doctors");
                break;
            }

            default:
                resp.sendRedirect(req.getContextPath() + "/admin/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session check
        HttpSession session = req.getSession(false);
        if (session == null || !"ADMIN".equals(session.getAttribute("userRole"))) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String path = req.getPathInfo();
        if (path == null) path = "/";

        if ("/save-doctor".equals(path)) {

            String name           = req.getParameter("name") != null ? req.getParameter("name").trim() : "";
            String email          = req.getParameter("email") != null ? req.getParameter("email").trim() : "";
            String password       = req.getParameter("password") != null ? req.getParameter("password").trim() : "";
            String specialization = req.getParameter("specialization") != null ? req.getParameter("specialization").trim() : "";
            String qualification  = req.getParameter("qualification") != null ? req.getParameter("qualification").trim() : "";
            String phone          = req.getParameter("phone") != null ? req.getParameter("phone").trim() : "";
            String expStr         = req.getParameter("experience");
            int experience        = (expStr != null && !expStr.isEmpty()) ? Integer.parseInt(expStr) : 0;

            // Validate
            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || specialization.isEmpty()) {
                req.setAttribute("error", "Name, Email, Password and Specialization are required.");
                req.getRequestDispatcher("/admin-add-doctor.jsp").forward(req, resp);
                return;
            }

            // Check duplicate email
            if (userDAO.emailExists(email)) {
                req.setAttribute("error", "Email already exists.");
                req.getRequestDispatcher("/admin-add-doctor.jsp").forward(req, resp);
                return;
            }

            // Create user account for doctor
            User user = new User(name, email, password, "DOCTOR");
            boolean userSaved = userDAO.save(user);

            if (!userSaved) {
                req.setAttribute("error", "Failed to create doctor account.");
                req.getRequestDispatcher("/admin-add-doctor.jsp").forward(req, resp);
                return;
            }

            // Find the saved user to get their id
            User savedUser = userDAO.findByEmailAndPassword(email, password);

            // Create doctor profile
            Doctor doctor = new Doctor();
            doctor.setName(name);
            doctor.setSpecialization(specialization);
            doctor.setQualification(qualification);
            doctor.setExperience(experience);
            doctor.setPhone(phone);
            doctor.setUserId(savedUser.getId());
            doctorDAO.save(doctor);

            resp.sendRedirect(req.getContextPath() + "/admin/doctors?success=added");
        }

        if ("/update-appointment".equals(path)) {
            String idStr  = req.getParameter("id");
            String status = req.getParameter("status");
            if (idStr != null && status != null) {
                int id = Integer.parseInt(idStr);
                Appointment appointment = appointmentDAO.findById(id);
                if (appointment != null) {
                    appointment.setStatus(status);
                    appointmentDAO.update(appointment);
                }
            }
            resp.sendRedirect(req.getContextPath() + "/admin/appointments");
        }
    }
}

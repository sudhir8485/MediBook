package com.da.servlet;

import com.da.dao.AppointmentDAO;
import com.da.dao.DoctorDAO;
import com.da.entity.Appointment;
import com.da.entity.Doctor;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/patient/*")
public class PatientServlet extends HttpServlet {

    private DoctorDAO doctorDAO = new DoctorDAO();
    private AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session check
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        if (!"PATIENT".equals(session.getAttribute("userRole"))) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String path = req.getPathInfo(); // e.g. /dashboard, /doctors
        if (path == null) path = "/dashboard";

        switch (path) {
            case "/dashboard": {
                int patientId = (int) session.getAttribute("userId");
                List<Appointment> appointments = appointmentDAO.findByPatientId(patientId);
                req.setAttribute("appointments", appointments);
                req.getRequestDispatcher("/patient-dashboard.jsp").forward(req, resp);
                break;
            }

            case "/doctors": {
                String spec = req.getParameter("specialization");
                List<Doctor> doctors;
                List<String> specializations = doctorDAO.findAllSpecializations();

                if (spec != null && !spec.isEmpty()) {
                    doctors = doctorDAO.findBySpecialization(spec);
                } else {
                    doctors = doctorDAO.findAll();
                }

                req.setAttribute("doctors", doctors);
                req.setAttribute("specializations", specializations);
                req.setAttribute("selectedSpec", spec);
                req.getRequestDispatcher("/doctor-list.jsp").forward(req, resp);
                break;
            }

            default:
                resp.sendRedirect(req.getContextPath() + "/patient/dashboard");
        }
    }
}

package com.da.servlet;

import com.da.dao.AppointmentDAO;
import com.da.dao.DoctorDAO;
import com.da.dao.TimeSlotDAO;
import com.da.entity.Appointment;
import com.da.entity.Doctor;
import com.da.entity.TimeSlot;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/doctor/*")
public class DoctorServlet extends HttpServlet {

    private DoctorDAO doctorDAO = new DoctorDAO();
    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private TimeSlotDAO timeSlotDAO = new TimeSlotDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session check
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        if (!"DOCTOR".equals(session.getAttribute("userRole"))) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String path = req.getPathInfo();
        if (path == null) path = "/dashboard";

        switch (path) {

            case "/dashboard": {
                Integer doctorId = (Integer) session.getAttribute("doctorId");
                List<Appointment> appointments = null;
                Doctor doctor = null;

                if (doctorId != null) {
                    appointments = appointmentDAO.findByDoctorId(doctorId);
                    doctor = doctorDAO.findById(doctorId);
                }

                req.setAttribute("appointments", appointments);
                req.setAttribute("doctor", doctor);
                req.getRequestDispatcher("/doctor-dashboard.jsp").forward(req, resp);
                break;
            }

            case "/slots": {
                // Show slot management page
                Integer doctorId = (Integer) session.getAttribute("doctorId");
                String date = req.getParameter("date");
                List<TimeSlot> slots = null;

                if (doctorId != null && date != null && !date.isEmpty()) {
                    slots = timeSlotDAO.findByDoctorAndDate(doctorId, date);
                }

                req.setAttribute("slots", slots);
                req.setAttribute("selectedDate", date);
                req.getRequestDispatcher("/doctor-slots.jsp").forward(req, resp);
                break;
            }

            case "/confirm-appointment": {
                // Doctor confirms an appointment
                String idStr = req.getParameter("id");
                if (idStr != null) {
                    int appointmentId = Integer.parseInt(idStr);
                    Appointment appointment = appointmentDAO.findById(appointmentId);
                    if (appointment != null && "PENDING".equals(appointment.getStatus())) {
                        appointment.setStatus("CONFIRMED");
                        appointmentDAO.update(appointment);
                    }
                }
                resp.sendRedirect(req.getContextPath() + "/doctor/dashboard");
                break;
            }

            default:
                resp.sendRedirect(req.getContextPath() + "/doctor/dashboard");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Session check
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String path = req.getPathInfo();
        if (path == null) path = "/";

        if ("/add-slot".equals(path)) {
            // Add a new time slot
            Integer doctorId = (Integer) session.getAttribute("doctorId");
            String date     = req.getParameter("date");
            String slotTime = req.getParameter("slotTime");

            if (doctorId != null && date != null && slotTime != null
                    && !date.isEmpty() && !slotTime.isEmpty()) {

                // Prevent duplicate slot
                if (!timeSlotDAO.slotExists(doctorId, date, slotTime)) {
                    TimeSlot slot = new TimeSlot(doctorId, date, slotTime);
                    timeSlotDAO.save(slot);
                }
            }
            resp.sendRedirect(req.getContextPath() + "/doctor/slots?date=" + date);
        }

        if ("/delete-slot".equals(path)) {
            String slotIdStr = req.getParameter("slotId");
            String date      = req.getParameter("date");
            if (slotIdStr != null) {
                int slotId = Integer.parseInt(slotIdStr);
                TimeSlot slot = timeSlotDAO.findById(slotId);
                // Only delete if not booked
                if (slot != null && !slot.isBooked()) {
                    timeSlotDAO.delete(slotId);
                }
            }
            resp.sendRedirect(req.getContextPath() + "/doctor/slots?date=" + (date != null ? date : ""));
        }
    }
}

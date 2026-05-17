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

@WebServlet("/booking/*")
public class BookingServlet extends HttpServlet {

    private DoctorDAO doctorDAO = new DoctorDAO();
    private TimeSlotDAO timeSlotDAO = new TimeSlotDAO();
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

        String path = req.getPathInfo();
        if (path == null) path = "/";

        switch (path) {

            case "/book": {
                // Show booking form for a specific doctor
                String doctorIdStr = req.getParameter("doctorId");
                if (doctorIdStr == null) {
                    resp.sendRedirect(req.getContextPath() + "/patient/doctors");
                    return;
                }
                int doctorId = Integer.parseInt(doctorIdStr);
                Doctor doctor = doctorDAO.findById(doctorId);
                if (doctor == null) {
                    resp.sendRedirect(req.getContextPath() + "/patient/doctors");
                    return;
                }

                // Get selected date (default today)
                String date = req.getParameter("date");
                List<TimeSlot> availableSlots = null;
                if (date != null && !date.isEmpty()) {
                    availableSlots = timeSlotDAO.findAvailableSlots(doctorId, date);
                }

                req.setAttribute("doctor", doctor);
                req.setAttribute("selectedDate", date);
                req.setAttribute("availableSlots", availableSlots);
                req.getRequestDispatcher("/book-appointment.jsp").forward(req, resp);
                break;
            }

            case "/cancel": {
                // Cancel an appointment
                String appointmentIdStr = req.getParameter("id");
                if (appointmentIdStr == null) {
                	resp.sendRedirect(req.getContextPath() + "/patient/dashboard?success=cancelled");
                    return;
                }
                
                int appointmentId = Integer.parseInt(appointmentIdStr);
                Appointment appointment = appointmentDAO.findById(appointmentId);

                int patientId = (int) session.getAttribute("userId");

                // Only the owner patient can cancel
                if (appointment != null && appointment.getPatientId() == patientId
                        && !"CANCELLED".equals(appointment.getStatus())) {

                    appointment.setStatus("CANCELLED");
                    appointmentDAO.update(appointment);

                    // Free the time slot
                    TimeSlot slot = timeSlotDAO.findById(appointment.getSlotId());
                    if (slot != null) {
                        slot.setBooked(false);
                        timeSlotDAO.update(slot);
                    }
                }
                resp.sendRedirect(req.getContextPath() + "/patient/dashboard");
                break;
            }

            default:
                resp.sendRedirect(req.getContextPath() + "/patient/dashboard");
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

        if ("/confirm".equals(path)) {

            int patientId   = (int) session.getAttribute("userId");
            String patientName = (String) session.getAttribute("userName");

            String doctorIdStr = req.getParameter("doctorId");
            String slotIdStr   = req.getParameter("slotId");
            String date        = req.getParameter("date");
            String notes       = req.getParameter("notes");

            if (doctorIdStr == null || slotIdStr == null || date == null || date.isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/patient/doctors");
                return;
            }

            int doctorId = Integer.parseInt(doctorIdStr);
            int slotId   = Integer.parseInt(slotIdStr);

            // Get slot and check it is still free
            TimeSlot slot = timeSlotDAO.findById(slotId);
            if (slot == null || slot.isBooked()) {
                req.setAttribute("error", "Sorry, this slot is no longer available. Please choose another.");
                Doctor doctor = doctorDAO.findById(doctorId);
                List<TimeSlot> availableSlots = timeSlotDAO.findAvailableSlots(doctorId, date);
                req.setAttribute("doctor", doctor);
                req.setAttribute("selectedDate", date);
                req.setAttribute("availableSlots", availableSlots);
                req.getRequestDispatcher("/book-appointment.jsp").forward(req, resp);
                return;
            }

            // Get doctor info
            Doctor doctor = doctorDAO.findById(doctorId);

            // Create appointment
            Appointment appointment = new Appointment();
            appointment.setPatientId(patientId);
            appointment.setPatientName(patientName);
            appointment.setDoctorId(doctorId);
            appointment.setDoctorName(doctor != null ? doctor.getName() : "");
            appointment.setAppointmentDate(date);
            appointment.setSlotTime(slot.getSlotTime());
            appointment.setSlotId(slotId);
            appointment.setStatus("PENDING");
            appointment.setNotes(notes);

            boolean saved = appointmentDAO.save(appointment);

            if (saved) {
                // Mark slot as booked
                slot.setBooked(true);
                timeSlotDAO.update(slot);
                resp.sendRedirect(req.getContextPath() + "/patient/dashboard?success=booked");
            } else {
                req.setAttribute("error", "Booking failed. Please try again.");
                req.getRequestDispatcher("/book-appointment.jsp").forward(req, resp);
            }
        }
    }
}

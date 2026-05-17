package com.da.servlet;

import com.da.dao.AppointmentDAO;
import com.da.entity.Appointment;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/doctor/confirm-appointment")
public class ConfirmAppointmentServlet extends HttpServlet {

    private AppointmentDAO appointmentDAO = new AppointmentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idParam = req.getParameter("id");

        if (idParam != null) {

            int id = Integer.parseInt(idParam);

            Appointment appointment = appointmentDAO.findById(id);

            if (appointment != null) {

                appointment.setStatus("CONFIRMED");

                appointmentDAO.update(appointment);
            }
        }

        resp.sendRedirect(req.getContextPath() + "/doctor/dashboard?success=confirmed");
    }
}
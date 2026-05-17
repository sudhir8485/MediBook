package com.da.dao;

import com.da.entity.Appointment;
import com.da.util.JpaUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class AppointmentDAO {
	

    // Book a new appointment
    public boolean save(Appointment appointment) {
        javax.persistence.EntityManager em = JpaUtil.getEm();
        
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(appointment);
        et.commit();
        return true;
    }

    // Update appointment (status change)
    public boolean update(Appointment appointment) {
    	EntityManager em = JpaUtil.getEm();
        
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.merge(appointment);
        et.commit();
        return true;
    }

    // Find by id
    public Appointment findById(int id) {

    	EntityManager em = JpaUtil.getEm();
    	return em.find(Appointment.class, id);
    	
    	
    }

    // Get all appointments for a patient
    public List<Appointment> findByPatientId(int patientId) {
        EntityManager em = JpaUtil.getEm(); // add this line
        javax.persistence.Query query = em.createQuery("FROM Appointment WHERE patientId = :patientId ORDER BY appointmentDate DESC");
        query.setParameter("patientId", patientId);
        return query.getResultList();
    }

    public List<Appointment> findByDoctorId(int doctorId) {
        EntityManager em = JpaUtil.getEm(); // add this line
        javax.persistence.Query query = em.createQuery("FROM Appointment WHERE doctorId = :doctorId ORDER BY appointmentDate DESC");
        query.setParameter("doctorId", doctorId);
        return query.getResultList();
    }

    // Get all appointments (admin)
    public List<Appointment> findAll() {
    	EntityManager em = JpaUtil.getEm();
        javax.persistence.Query query = em.createQuery(
                    "FROM Appointment ORDER BY appointmentDate DESC");
        
        return query.getResultList();
        
    }

    // Count total appointments
    public long countAll() {
    	EntityManager em = JpaUtil.getEm();
        return (long) em.createQuery("SELECT COUNT(a) FROM Appointment a").getSingleResult();
      
        
    }

    // Count appointments by status
    public long countByStatus(String status) {
    	EntityManager em = JpaUtil.getEm();

        javax.persistence.Query query = em.createQuery(
                "SELECT COUNT(a) FROM Appointment a WHERE a.status = :status");

        query.setParameter("status", status);

        return (long) query.getSingleResult();
    }
}

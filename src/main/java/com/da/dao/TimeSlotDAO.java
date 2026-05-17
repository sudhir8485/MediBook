package com.da.dao;

import com.da.entity.TimeSlot;
import com.da.util.JpaUtil;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

public class TimeSlotDAO {

    // Save slot
    public boolean save(TimeSlot slot) {

        EntityManager em = JpaUtil.getEm();

        EntityTransaction et = em.getTransaction();

        et.begin();
        em.persist(slot);
        et.commit();

        em.close();

        return true;
    }

    // Update slot
    public boolean update(TimeSlot slot) {

        EntityManager em = JpaUtil.getEm();

        EntityTransaction et = em.getTransaction();

        et.begin();
        em.merge(slot);
        et.commit();

        em.close();

        return true;
    }

    // Find slot by id
    public TimeSlot findById(int id) {

        EntityManager em = JpaUtil.getEm();

        TimeSlot slot = em.find(TimeSlot.class, id);

        em.close();

        return slot;
    }

    // Find available slots
    public List<TimeSlot> findAvailableSlots(int doctorId, String date) {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "FROM TimeSlot WHERE doctorId = :doctorId AND date = :date AND booked = false");

        query.setParameter("doctorId", doctorId);
        query.setParameter("date", date);

        List<TimeSlot> list = query.getResultList();

        em.close();

        return list;
    }

    // Find all slots by doctor and date
    public List<TimeSlot> findByDoctorAndDate(int doctorId, String date) {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "FROM TimeSlot WHERE doctorId = :doctorId AND date = :date");

        query.setParameter("doctorId", doctorId);
        query.setParameter("date", date);

        List<TimeSlot> list = query.getResultList();

        em.close();

        return list;
    }

    // Check slot exists
    public boolean slotExists(int doctorId, String date, String slotTime) {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "SELECT COUNT(t) FROM TimeSlot t WHERE t.doctorId = :doctorId " +
                "AND t.date = :date AND t.slotTime = :slotTime");

        query.setParameter("doctorId", doctorId);
        query.setParameter("date", date);
        query.setParameter("slotTime", slotTime);

        long count = (long) query.getSingleResult();

        em.close();

        return count > 0;
    }

    // Delete slot
    public boolean delete(int id) {

        EntityManager em = JpaUtil.getEm();

        EntityTransaction et = em.getTransaction();

        et.begin();

        TimeSlot slot = em.find(TimeSlot.class, id);

        if (slot != null) {
            em.remove(slot);
        }

        et.commit();

        em.close();

        return true;
    }
}
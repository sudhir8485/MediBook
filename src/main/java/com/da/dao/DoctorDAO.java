package com.da.dao;

import com.da.entity.Doctor;
import com.da.util.JpaUtil;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

public class DoctorDAO {

    // Save doctor
    public boolean save(Doctor doctor) {

        EntityManager em = JpaUtil.getEm();

        EntityTransaction et = em.getTransaction();

        et.begin();
        em.persist(doctor);
        et.commit();

        em.close();

        return true;
    }

    // Update doctor
    public boolean update(Doctor doctor) {

        EntityManager em = JpaUtil.getEm();

        EntityTransaction et = em.getTransaction();

        et.begin();
        em.merge(doctor);
        et.commit();

        em.close();

        return true;
    }

    // Delete doctor
    public boolean delete(int id) {

        EntityManager em = JpaUtil.getEm();

        EntityTransaction et = em.getTransaction();

        et.begin();

        Doctor doctor = em.find(Doctor.class, id);

        if (doctor != null) {
            em.remove(doctor);
        }

        et.commit();

        em.close();

        return true;
    }

    // Find all doctors
    public List<Doctor> findAll() {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery("FROM Doctor");

        List<Doctor> list = query.getResultList();

        em.close();

        return list;
    }

    // Find doctor by id
    public Doctor findById(int id) {

        EntityManager em = JpaUtil.getEm();

        Doctor doctor = em.find(Doctor.class, id);

        em.close();

        return doctor;
    }

    // Find doctor by userId
    public Doctor findByUserId(int userId) {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "FROM Doctor WHERE userId = :userId");

        query.setParameter("userId", userId);

        List<Doctor> list = query.getResultList();

        em.close();

        return list.isEmpty() ? null : list.get(0);
    }

    // Find by specialization
    public List<Doctor> findBySpecialization(String specialization) {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "FROM Doctor WHERE specialization = :spec");

        query.setParameter("spec", specialization);

        List<Doctor> list = query.getResultList();

        em.close();

        return list;
    }

    // Get all specializations
    public List<String> findAllSpecializations() {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "SELECT DISTINCT d.specialization FROM Doctor d");

        List<String> list = query.getResultList();

        em.close();

        return list;
    }
}
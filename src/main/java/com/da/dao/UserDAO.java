package com.da.dao;

import com.da.entity.User;
import com.da.util.JpaUtil;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

public class UserDAO {

    // Save user
    public boolean save(User user) {

        EntityManager em = JpaUtil.getEm();

        EntityTransaction et = em.getTransaction();

        et.begin();
        em.persist(user);
        et.commit();

        em.close();

        return true;
    }

    // Login
    public User findByEmailAndPassword(String email, String password) {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "FROM User WHERE email = :email AND password = :password");

        query.setParameter("email", email);
        query.setParameter("password", password);

        List<User> list = query.getResultList();

        em.close();

        return list.isEmpty() ? null : list.get(0);
    }

    // Check email exists
    public boolean emailExists(String email) {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "SELECT COUNT(u) FROM User u WHERE u.email = :email");

        query.setParameter("email", email);

        long count = (long) query.getSingleResult();

        em.close();

        return count > 0;
    }

    // Find user by id
    public User findById(int id) {

        EntityManager em = JpaUtil.getEm();

        User user = em.find(User.class, id);

        em.close();

        return user;
    }

    // Find users by role
    public List<User> findByRole(String role) {

        EntityManager em = JpaUtil.getEm();

        Query query = em.createQuery(
                "FROM User WHERE role = :role");

        query.setParameter("role", role);

        List<User> list = query.getResultList();

        em.close();

        return list;
    }
}
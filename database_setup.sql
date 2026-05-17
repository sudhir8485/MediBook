-- ============================================================
--  Doctor Appointment System - Database Setup
--  Run this in MySQL Workbench or MySQL CLI before starting
-- ============================================================

-- 1. Create the database
CREATE DATABASE IF NOT EXISTS doctor_appointment_db;
USE doctor_appointment_db;

-- 2. Tables are auto-created by Hibernate (hbm2ddl.auto=update)
--    Just insert the admin user manually after first run:

-- Run the application once so Hibernate creates the tables,
-- then insert the admin account:

INSERT INTO users (name, email, password, role)
VALUES ('Admin', 'admin@gmail.com', 'admin', 'ADMIN');

-- ============================================================
--  Default Login Credentials
-- ============================================================
--  ADMIN   → admin@medibook.com   / admin123
--  DOCTOR  → Created by Admin via the Add Doctor form
--  PATIENT → Self-registration at /register
-- ============================================================

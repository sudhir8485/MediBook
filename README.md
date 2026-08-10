MediBook -- Doctor Appointment Management System
MediBook is a role-based web application designed to manage doctor
profiles, patient registrations, appointment slots, and the complete
doctor appointment workflow.

The project was developed as a Java web application using Servlets,
JSP, JPA/Hibernate, PostgreSQL, and Maven, following an MVC-style
architecture with separate DAO, entity, servlet, and presentation
layers.

✨ Features
👨‍💼 Admin
Secure admin login with session-based authorization

Admin dashboard with appointment statistics

Add and manage doctor profiles

View registered patients

View and manage all appointments

Monitor pending, confirmed, and cancelled appointments

👨‍⚕️ Doctor
Doctor-specific dashboard

Manage available appointment slots

Add slots for specific dates and times

Prevent duplicate slots

Delete unbooked slots

View patient appointments

Confirm appointments

👤 Patient
Patient registration and login

Browse available doctors

Filter doctors by specialization

View available appointment slots

Book appointments

Add appointment notes

View appointment history

Cancel appointments

Prevent unauthorized cancellation of another patient's appointment

🔄 Appointment Workflow
Doctor creates available slot
            ↓
Patient selects doctor + date + slot
            ↓
        Appointment booked
            ↓
       Status: PENDING
            ↓
     Doctor confirms booking
            ↓
      Status: CONFIRMED

Cancellation:
Appointment cancelled
            ↓
       Slot released
            ↓
     Slot becomes available
🏗️ Architecture
The application follows an MVC-oriented layered structure:

                    ┌─────────────────────┐
                    │       Browser       │
                    │   JSP / HTML / CSS  │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │      Servlets       │
                    │  Controller Layer   │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │        DAO          │
                    │  Data Access Layer  │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    JPA / Hibernate  │
                    │   Persistence Layer │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │     PostgreSQL      │
                    │      Database       │
                    └─────────────────────┘
🧩 Main Components
Entities
User -- stores patient, doctor, and admin account information

Doctor -- stores doctor profile, specialization, qualification,
experience, and contact information

TimeSlot -- stores doctor availability for a date and time

Appointment -- stores patient/doctor appointment details and
status

DAO Layer
UserDAO

DoctorDAO

TimeSlotDAO

AppointmentDAO

Servlet Layer
LoginServlet

RegisterServlet

LogoutServlet

AdminServlet

DoctorServlet

PatientServlet

BookingServlet

ConfirmAppointmentServlet

Presentation Layer
The UI is implemented using JSP pages and CSS, including: - Login and
registration - Admin dashboard - Doctor dashboard - Patient dashboard -
Doctor listing and specialization filtering - Appointment booking -
Doctor slot management - Appointment management

🛠️ Tech Stack
Technology Purpose

Java 11 Application development
Java Servlets 4.0 Request handling and controllers
JSP 2.3 Server-side presentation
JSTL JSP support
JPA 2.1 Persistence API
Hibernate 5.6 ORM implementation
PostgreSQL Relational database
Maven Dependency and build management
HTML/CSS Frontend
Apache Tomcat Servlet/JSP application server

📁 Project Structure
DoctorAppointment/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/da/
│       │       ├── dao/
│       │       │   ├── AppointmentDAO.java
│       │       │   ├── DoctorDAO.java
│       │       │   ├── TimeSlotDAO.java
│       │       │   └── UserDAO.java
│       │       │
│       │       ├── entity/
│       │       │   ├── Appointment.java
│       │       │   ├── Doctor.java
│       │       │   ├── TimeSlot.java
│       │       │   └── User.java
│       │       │
│       │       ├── servlet/
│       │       │   ├── AdminServlet.java
│       │       │   ├── BookingServlet.java
│       │       │   ├── ConfirmAppointmentServlet.java
│       │       │   ├── DoctorServlet.java
│       │       │   ├── LoginServlet.java
│       │       │   ├── LogoutServlet.java
│       │       │   ├── PatientServlet.java
│       │       │   └── RegisterServlet.java
│       │       │
│       │       └── util/
│       │           └── JpaUtil.java
│       │
│       ├── resources/
│       │   └── META-INF/
│       │       └── persistence.xml
│       │
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           ├── css/
│           │   └── style.css
│           ├── admin-*.jsp
│           ├── doctor-*.jsp
│           ├── patient-dashboard.jsp
│           ├── book-appointment.jsp
│           ├── doctor-list.jsp
│           ├── login.jsp
│           ├── register.jsp
│           └── index.jsp
│
├── database_setup.sql
├── pom.xml
└── README.md
🚀 Getting Started
Prerequisites
Install the following:

JDK 11 or compatible JDK

Apache Maven

PostgreSQL

Apache Tomcat 9.x or another servlet container compatible with
the javax.servlet APIs used by this project

Eclipse/IntelliJ IDEA/VS Code with Java and Maven support

1. Clone the repository
git clone https://github.com/YOUR_USERNAME/MediBook-Doctor-Appointment.git
cd MediBook-Doctor-Appointment
Replace YOUR_USERNAME with your GitHub username and adjust the
repository name if necessary.

2. Create a PostgreSQL database
Create a database in PostgreSQL:

CREATE DATABASE medibook;
The application currently uses the PostgreSQL JDBC configuration in:

src/main/resources/META-INF/persistence.xml
Update the database URL, username, and password to match your local
PostgreSQL installation.

For example:

<property name="javax.persistence.jdbc.url"
          value="jdbc:postgresql://localhost:5432/medibook" />

<property name="javax.persistence.jdbc.user"
          value="postgres" />

<property name="javax.persistence.jdbc.password"
          value="YOUR_PASSWORD" />
Important: Do not commit your real database password to GitHub.
For a public repository, move credentials to environment/configuration
outside source control.

3. Build the project
From the directory containing pom.xml:

mvn clean package
This generates:

target/DoctorAppointment.war
4. Deploy to Tomcat
Copy the generated WAR file into the Tomcat webapps directory:

target/DoctorAppointment.war
        ↓
Tomcat/webapps/
Start Tomcat and open:

http://localhost:8080/DoctorAppointment/
🔐 Authentication & Authorization
MediBook uses HttpSession to maintain logged-in user information.

The session stores values such as:

userId
userName
userEmail
userRole
doctorId
Access to Admin, Doctor, and Patient routes is checked using the
authenticated session and role.

Supported roles:

ADMIN
DOCTOR
PATIENT
🗄️ Database
Hibernate is configured with:

hibernate.hbm2ddl.auto = update
This allows Hibernate to create/update the required tables based on the
entity mappings.

Main tables/entities include:

users
doctors
time_slots
appointments
📌 Current Project Notes
The application uses JPA/Hibernate with PostgreSQL.

The project contains a legacy database_setup.sql file whose
comments/setup instructions reference MySQL. The current application
configuration in persistence.xml uses PostgreSQL, so PostgreSQL
configuration should be followed when running the current version.

Authentication currently uses session management and
application-level role checks.

Passwords should be hashed before using this project in a production
environment.

🔮 Future Improvements
Possible improvements for a production-ready version:

Add password hashing using BCrypt/Argon2

Add stronger server-side input validation

Replace string-based dates/times with Java date/time types

Add JPA relationships such as @ManyToOne and @OneToMany

Add database-level constraints for appointment/slot consistency

Add CSRF protection

Add centralized authorization filters

Add pagination and search for large datasets

Add email/SMS appointment notifications

Add automated tests with JUnit

Migrate to Spring Boot and Spring Security for a modern backend
architecture

Add REST APIs for a separate frontend/mobile application

🎯 Learning Outcomes
This project provided hands-on experience with:

Java web application development

MVC architecture

Servlet request/response handling

JSP and JSTL

Session-based authentication and authorization

DAO design pattern

JPA/Hibernate ORM

PostgreSQL database integration

Maven project management

CRUD operations

Appointment and slot business logic

Role-based application workflows

👨‍💻 Author
Sudhir Dhawade

B.E. Information Technology
Pune, India

⭐ If you find this project useful, consider giving the repository a
star.

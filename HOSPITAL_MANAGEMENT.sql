CREATE DATABASE IF NOT EXISTS HOSPITAL_MANAGEMENT;

USE HOSPITAL_MANAGEMENT;

CREATE TABLE PATIENTS (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT,
    gender VARCHAR(20),
    phone VARCHAR(20),
    disease VARCHAR(100)
);

CREATE TABLE DOCTORS (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100),
    phone VARCHAR(20)
);

CREATE TABLE APPOINTMENTS (
    id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATE,
    appointment_time TIME,
    reason VARCHAR(255),

    FOREIGN KEY (patient_id)
        REFERENCES PATIENTS(id)
        ON DELETE CASCADE,

    FOREIGN KEY (doctor_id)
        REFERENCES DOCTORS(id)
        ON DELETE CASCADE
);

CREATE TABLE BILLING (
    id INT PRIMARY KEY AUTO_INCREMENT,
    patient_id INT NOT NULL,
    appointment_id INT NOT NULL,
    consultation_fee DECIMAL(10,2),
    medicine_charge DECIMAL(10,2),
    room_charge DECIMAL(10,2),
    total_amount DECIMAL(10,2),

    FOREIGN KEY (patient_id)
        REFERENCES PATIENTS(id)
        ON DELETE CASCADE,

    FOREIGN KEY (appointment_id)
        REFERENCES APPOINTMENTS(id)
        ON DELETE CASCADE
);

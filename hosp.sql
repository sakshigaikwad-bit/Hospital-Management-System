
CREATE DATABASE HospitalDB;

USE HospitalDB;


CREATE TABLE Patient (
    patient_id INT PRIMARY KEY,
    patient_name VARCHAR(50),
    age INT,
    gender VARCHAR(10),
    phone VARCHAR(15),
    address VARCHAR(100)
);


CREATE TABLE Doctor (
    doctor_id INT PRIMARY KEY,
    doctor_name VARCHAR(50),
    specialization VARCHAR(50),
    phone VARCHAR(15)
);


CREATE TABLE Appointment (
    appointment_id INT PRIMARY KEY,
    patient_id INT,
    doctor_id INT,
    appointment_date DATE,
    reason VARCHAR(100),
    FOREIGN KEY (patient_id) REFERENCES Patient(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES Doctor(doctor_id)
);


CREATE TABLE Billing (
    bill_id INT PRIMARY KEY,
    patient_id INT,
    amount DECIMAL(10,2),
    payment_status VARCHAR(20),
    FOREIGN KEY (patient_id) REFERENCES Patient(patient_id)
);


CREATE TABLE Emergency_Ward (
    emergency_id INT PRIMARY KEY,
    patient_id INT,
    emergency_type VARCHAR(50),
    admission_date DATE,
    FOREIGN KEY (patient_id) REFERENCES Patient(patient_id)
);


SHOW TABLES;
USE HospitalDB;

	

SELECT * FROM Doctor;

SELECT * FROM Appointment;

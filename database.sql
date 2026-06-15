
CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

-- 1. User Table (Authentication & Authorization)
CREATE TABLE IF NOT EXISTS user (
    userId INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('Admin', 'Receptionist', 'Doctor') NOT NULL
);

-- 2. Doctor Table
CREATE TABLE IF NOT EXISTS doctor (
    doctorId INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100)
);

-- 3. Patient Table
CREATE TABLE IF NOT EXISTS patient (
    patientId INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(10) NOT NULL,
    address TEXT,
    phone VARCHAR(20)
);

-- 4. Appointment Table
CREATE TABLE IF NOT EXISTS appointment (
    appId INT AUTO_INCREMENT PRIMARY KEY,
    patientId INT,
    doctorId INT,
    date DATE NOT NULL,
    time TIME NOT NULL,
    status ENUM('Scheduled', 'Completed', 'Cancelled') DEFAULT 'Scheduled',
    notes TEXT,
    FOREIGN KEY (patientId) REFERENCES patient(patientId) ON DELETE CASCADE,
    FOREIGN KEY (doctorId) REFERENCES doctor(doctorId) ON DELETE CASCADE
);

-- Seed Initial Users (Password for all accounts is 'admin123')
INSERT INTO user (username, password, role) VALUES 
('admin', 'admin123', 'Admin'),
('staff', 'admin123', 'Receptionist'),
('doctor', 'admin123', 'Doctor')
ON DUPLICATE KEY UPDATE username=username;

-- Seed Sample Data for Testing
INSERT INTO doctor (name, specialization, phone, email) VALUES 
('Dr. Emily Stone', 'Cardiology', '555-0192', 'emily.stone@hospital.com'),
('Dr. Alan Grant', 'Pediatrics', '555-0143', 'alan.grant@hospital.com');

INSERT INTO patient (name, age, gender, address, phone) VALUES 
('John Doe', 45, 'Male', '123 Elm St, NY', '555-1234'),
('Jane Smith', 29, 'Female', '456 Oak Ave, CA', '555-5678');
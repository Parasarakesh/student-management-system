-- ===================================================
-- Student Management System - Database Schema
-- ===================================================

CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    age         INT NOT NULL,
    course      VARCHAR(100) NOT NULL,
    email       VARCHAR(100) UNIQUE NOT NULL,
    phone       VARCHAR(15)
);

-- Sample data (optional)
INSERT INTO students (name, age, course, email, phone) VALUES
('Aarav Sharma', 20, 'Computer Science', 'aarav@example.com', '9876543210'),
('Diya Patel', 21, 'Information Technology', 'diya@example.com', '9876500000');

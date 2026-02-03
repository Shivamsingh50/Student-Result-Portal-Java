CREATE DATABASE student_result_portal;
USE student_result_portal;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    roll_no VARCHAR(20),
    marks INT
);

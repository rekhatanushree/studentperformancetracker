CREATE DATABASE student_db;
USE student_db;

CREATE TABLE marks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    subject VARCHAR(100),
    marks INT
);

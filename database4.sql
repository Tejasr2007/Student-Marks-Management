
CREATE DATABASE marks_db;

USE marks_db;

CREATE TABLE student_marks (
    mark_id INT PRIMARY KEY,
    student_id INT,
    subject VARCHAR(100),
    marks INT,
    result VARCHAR(20)
);

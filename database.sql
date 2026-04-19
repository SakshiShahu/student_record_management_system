-- ============================================
-- RUN THIS IN MySQL Workbench BEFORE running the Java project
-- ============================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS student_db;

-- Step 2: Use it
USE student_db;

-- Step 3: Create the students table
CREATE TABLE IF NOT EXISTS students (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100)  NOT NULL,
    roll_number VARCHAR(20)   NOT NULL UNIQUE,
    branch      VARCHAR(50)   NOT NULL,
    marks       DOUBLE        NOT NULL
);

-- Step 4 (optional): Add some sample data to test
INSERT INTO students (name, roll_number, branch, marks) VALUES
('Sakshi Shahu',   'CSE001', 'CSE', 91.5),
('Rishabh Upadhyay', 'CSE002', 'CSE', 88.0),
('Anjali Mehta',   'CSE003', 'CSE', 76.3);

-- Step 5: Verify
SELECT * FROM students;

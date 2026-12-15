
-- ==========================================
-- OLD AGE HOME VOLUNTEER COORDINATION PORTAL
-- Database Developer: Member 3
-- ==========================================

-- Create Database
CREATE DATABASE IF NOT EXISTS old_age_home_portal;

USE old_age_home_portal;

-- ==========================================
-- 1. VOLUNTEERS TABLE
-- ==========================================

CREATE TABLE IF NOT EXISTS volunteers (
    volunteer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone VARCHAR(15) NOT NULL,
    password VARCHAR(255) NOT NULL,
    skills VARCHAR(500)
);

-- ==========================================
-- 2. OLD AGE HOMES TABLE
-- ==========================================

CREATE TABLE IF NOT EXISTS old_age_homes (
    home_id INT AUTO_INCREMENT PRIMARY KEY,
    home_name VARCHAR(150) NOT NULL,
    address VARCHAR(255) NOT NULL,
    contact_number VARCHAR(15) NOT NULL,
    description TEXT
);

-- ==========================================
-- 3. VISIT REQUESTS TABLE
-- ==========================================

CREATE TABLE IF NOT EXISTS visit_requests (
    request_id INT AUTO_INCREMENT PRIMARY KEY,
    volunteer_id INT NOT NULL,
    home_id INT NOT NULL,
    visit_date DATE NOT NULL,
    visit_time TIME NOT NULL,
    activity VARCHAR(255) NOT NULL,

    status ENUM('Pending', 'Approved', 'Rejected')
    NOT NULL DEFAULT 'Pending',

    CONSTRAINT fk_volunteer
        FOREIGN KEY (volunteer_id)
        REFERENCES volunteers(volunteer_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_home
        FOREIGN KEY (home_id)
        REFERENCES old_age_homes(home_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- ==========================================
-- SAMPLE RECORDS
-- ==========================================

-- Volunteers
INSERT IGNORE INTO volunteers
(volunteer_id, name, email, phone, password, skills)
VALUES
(1, 'Rahul Kumar', 'rahul@gmail.com', '9876543210',
 'sample_hash_1', 'Teaching, Music'),
(2, 'Priya Sharma', 'priya@gmail.com', '9876543211',
 'sample_hash_2', 'Healthcare, Reading');

-- Old Age Homes
INSERT IGNORE INTO old_age_homes
(home_id, home_name, address, contact_number, description)
VALUES
(1, 'Sunshine Old Age Home', 'Bangalore, Karnataka',
 '9876543212', 'Providing care and support for senior citizens'),
(2, 'Peace Elder Care Centre', 'Mysore, Karnataka',
 '9876543213', 'A home for elderly people');

-- Visit Requests
INSERT IGNORE INTO visit_requests
(request_id, volunteer_id, home_id, visit_date,
 visit_time, activity, status)
VALUES
(1, 1, 1, '2027-01-15', '10:00:00',
 'Teaching and interaction', 'Pending'),
(2, 2, 2, '2027-01-16', '11:00:00',
 'Reading books', 'Approved');

-- ==========================================
-- TEST DATABASE
-- ==========================================

SELECT * FROM volunteers;

SELECT * FROM old_age_homes;

SELECT * FROM visit_requests;

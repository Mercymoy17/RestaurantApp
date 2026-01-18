-- Create database
CREATE DATABASE IF NOT EXISTS housing_db;
USE housing_db;

-- Create houses table
CREATE TABLE IF NOT EXISTS houses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    price DECIMAL(12,2) NOT NULL,
    bedrooms INT NOT NULL,
    location VARCHAR(255) NOT NULL,
    state VARCHAR(255) NOT NULL,
    zip_code VARCHAR(5) NOT NULL,
    status ENUM('AVAILABLE', 'PENDING', 'SOLD') DEFAULT 'AVAILABLE',
    description TEXT
);

-- Create tour_requests table
CREATE TABLE IF NOT EXISTS tour_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(10) NOT NULL,
    house_id BIGINT,
    request_date DATETIME(6) DEFAULT CURRENT_TIMESTAMP(6),
    status ENUM('PENDING', 'CONFIRMED', 'COMPLETED', 'CANCELLED') DEFAULT 'PENDING',
    FOREIGN KEY (house_id) REFERENCES houses(id) ON DELETE CASCADE
);

-- Insert sample houses
INSERT INTO houses (price, bedrooms, location, state, zip_code, status, description) VALUES
(450000.00, 3, 'Downtown Dallas', 'TX', '75201', 'AVAILABLE', 'Modern 3-bedroom house in downtown area'),
(320000.00, 2, 'Plano Suburb', 'TX', '75023', 'AVAILABLE', 'Cozy 2-bedroom house with garden'),
(680000.00, 4, 'Highland Park', 'TX', '75205', 'PENDING', 'Luxury 4-bedroom house with pool'),
(275000.00, 2, 'Richardson', 'TX', '75080', 'AVAILABLE', 'Affordable 2-bedroom starter home'),
(520000.00, 3, 'Frisco', 'TX', '75034', 'SOLD', 'Family-friendly 3-bedroom house'),
(380000.00, 3, 'Irving', 'TX', '75038', 'AVAILABLE', '3-bedroom house near schools'),
(750000.00, 5, 'University Park', 'TX', '75225', 'AVAILABLE', 'Spacious 5-bedroom executive home'),
(295000.00, 2, 'Garland', 'TX', '75040', 'PENDING', 'Updated 2-bedroom house'),
(425000.00, 3, 'Carrollton', 'TX', '75006', 'AVAILABLE', 'Move-in ready 3-bedroom house'),
(610000.00, 4, 'Allen', 'TX', '75013', 'AVAILABLE', '4-bedroom house with large yard');

-- Insert sample tour requests
INSERT INTO tour_requests (name, email, phone, house_id, request_date, status) VALUES
('John Smith', 'john.smith@email.com', '2145551234', 1, '2024-01-15 10:30:00.000000', 'PENDING'),
('Sarah Johnson', 'sarah.j@email.com', '2145555678', 2, '2024-01-16 14:15:00.000000', 'CONFIRMED'),
('Mike Davis', 'mike.davis@email.com', '2145559876', 4, '2024-01-17 09:45:00.000000', 'PENDING'),
('Lisa Wilson', 'lisa.wilson@email.com', '2145553456', 6, '2024-01-18 16:20:00.000000', 'COMPLETED'),
('David Brown', 'david.brown@email.com', '2145557890', 7, '2024-01-19 11:00:00.000000', 'PENDING');

-- Create admin user table (for Spring Security)
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(100) NOT NULL,
    enabled BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS authorities (
    username VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    FOREIGN KEY (username) REFERENCES users(username)
);

-- Insert admin user (password is BCrypt encoded 'admin123')
INSERT INTO users (username, password, enabled) VALUES 
('admin', '$2a$10$GRLdNijSQMUvl/au9ofL.eDDmxTRmVISBli/b.QuxiSiKk16yauK6', TRUE);

INSERT INTO authorities (username, authority) VALUES 
('admin', 'ROLE_ADMIN');
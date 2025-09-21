-- Create database
CREATE DATABASE IF NOT EXISTS onlinecourse;

-- Create user for the application
CREATE USER IF NOT EXISTS 'onlinecourse_user'@'localhost' IDENTIFIED BY 'onlinecourse_pass';

-- Grant all privileges on the onlinecourse database
GRANT ALL PRIVILEGES ON onlinecourse.* TO 'onlinecourse_user'@'localhost';

-- Flush privileges
FLUSH PRIVILEGES;

-- Show the database
SHOW DATABASES;

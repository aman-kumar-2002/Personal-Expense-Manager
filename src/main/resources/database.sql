-- Personal Expense Manager Database Schema
-- Run this script in MySQL Workbench

CREATE DATABASE IF NOT EXISTS myxpense;
USE myxpense;

-- Categories table
CREATE TABLE IF NOT EXISTS categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(200)
);

-- Expenses table
CREATE TABLE IF NOT EXISTS expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    amount DECIMAL(10, 2) NOT NULL,
    category_id INT NOT NULL,
    description VARCHAR(200),
    expense_date DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE CASCADE
);

-- Insert default categories
INSERT INTO categories (name, description) VALUES
('Food', 'Food and dining expenses'),
('Transport', 'Transportation costs'),
('Shopping', 'Shopping and purchases'),
('Bills', 'Utility bills and payments'),
('Entertainment', 'Entertainment and recreation'),
('Healthcare', 'Health and medical expenses'),
('Education', 'Educational expenses'),
('Other', 'Other miscellaneous expenses');


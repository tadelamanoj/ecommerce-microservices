-- create three databases and sample tables
CREATE DATABASE IF NOT EXISTS products_db;
CREATE DATABASE IF NOT EXISTS users_db;
CREATE DATABASE IF NOT EXISTS cart_db;

USE products_db;
CREATE TABLE IF NOT EXISTS products (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  description TEXT,
  price DOUBLE
);
INSERT INTO products (name, description, price) VALUES
('T-Shirt','Plain white T-shirt',9.99),
('Mug','Coffee mug',4.5);

USE users_db;
CREATE TABLE IF NOT EXISTS users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100) NOT NULL UNIQUE,
  email VARCHAR(255) NOT NULL UNIQUE,
  full_name VARCHAR(255)
);
INSERT INTO users (username,email,full_name) VALUES
('alice','alice@example.com','Alice Example'),
('bob','bob@example.com','Bob Example');

USE cart_db;
CREATE TABLE IF NOT EXISTS cart_items (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL,
  product_id BIGINT NOT NULL,
  quantity INT NOT NULL
);

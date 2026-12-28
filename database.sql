CREATE DATABASE laundry_db;
USE laundry_db;

CREATE TABLE users (
    user_id     INT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    role        ENUM('ADMIN','STAFF') NOT NULL,
    is_deleted  BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE customers (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    phone       VARCHAR(20) NOT NULL,
    address     VARCHAR(255),
    is_deleted  BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE services (
    service_id   INT AUTO_INCREMENT PRIMARY KEY,
    service_name VARCHAR(50) NOT NULL,
    price_per_kg DECIMAL(6,2) NOT NULL,
    is_deleted   BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE orders (
    order_id    INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    user_id     INT NOT NULL,
    order_date  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status      ENUM('RECEIVED','WASHING','READY','COLLECTED') NOT NULL DEFAULT 'RECEIVED',
    is_deleted  BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);

CREATE TABLE order_items (
    item_id    INT AUTO_INCREMENT PRIMARY KEY,
    order_id   INT NOT NULL,
    service_id INT NOT NULL,
    weight_kg  DECIMAL(6,2) NOT NULL,
    subtotal   DECIMAL(8,2) NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (service_id) REFERENCES services(service_id)
);
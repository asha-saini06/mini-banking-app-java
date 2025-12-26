CREATE DATABASE IF NOT EXISTS banking_app;
USE banking_app;

CREATE TABLE customer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cname VARCHAR(100) NOT NULL UNIQUE,
    pass_code INT NOT NULL,
    balance DOUBLE DEFAULT 0
);

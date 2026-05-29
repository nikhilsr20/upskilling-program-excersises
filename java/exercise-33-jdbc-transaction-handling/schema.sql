CREATE DATABASE IF NOT EXISTS bank;
USE bank;

CREATE TABLE IF NOT EXISTS accounts (
  id INT PRIMARY KEY,
  holder_name VARCHAR(100) NOT NULL,
  balance DECIMAL(10, 2) NOT NULL
);

INSERT INTO accounts (id, holder_name, balance) VALUES
(1, 'Alice', 5000.00),
(2, 'Bob', 2500.00)
ON DUPLICATE KEY UPDATE balance = VALUES(balance);

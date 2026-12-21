CREATE DATABASE smartwaste;

USE smartwaste;

CREATE TABLE users (

    id INT PRIMARY KEY AUTO_INCREMENT,

    username VARCHAR(50) UNIQUE,

    password VARCHAR(50),

    points INT DEFAULT 0

);

CREATE TABLE waste_entries (

    id INT PRIMARY KEY AUTO_INCREMENT,

    username VARCHAR(50),

    waste_type VARCHAR(20),

    quantity INT,

    reward_points INT,

    verified BOOLEAN DEFAULT FALSE,

    entry_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP

);

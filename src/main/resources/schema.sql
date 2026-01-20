CREATE DATABASE rate_limiter_db;
USE rate_limiter_db;
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'USER') DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE api_keys (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    api_key VARCHAR(255) NOT NULL UNIQUE,
    user_id BIGINT NOT NULL,
    plan ENUM('FREE', 'PRO') DEFAULT 'FREE',
    status ENUM('ACTIVE', 'BLOCKED') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_api_key_user
        FOREIGN KEY (user_id) REFERENCES users(id)
        ON DELETE CASCADE
);
CREATE TABLE usage_stats (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    api_key VARCHAR(255) NOT NULL,
    request_date DATE NOT NULL,
    total_requests INT DEFAULT 0,
    blocked_requests INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_usage_api_key
        FOREIGN KEY (api_key) REFERENCES api_keys(api_key)
        ON DELETE CASCADE,
    UNIQUE KEY uk_api_date (api_key, request_date)
);
CREATE INDEX idx_api_key ON api_keys(api_key);
CREATE INDEX idx_usage_date ON usage_stats(request_date);
INSERT INTO users (name, email, password, role)
VALUES (
    'Admin',
    'admin@ratelimiter.com',
    '$2a$10$dummyhashedpassword',
    'ADMIN'
);
SHOW TABLES;
DESC users;
DESC api_keys;
DESC usage_stats;

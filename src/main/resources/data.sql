-- Insert test user for form login testing
INSERT INTO users (name, email, password, provider, provider_id, picture)
VALUES ('Test User', 'test@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBaLbVfaO0d2tO', NULL, NULL, NULL)
ON DUPLICATE KEY UPDATE
name = VALUES(name),
email = VALUES(email),
password = VALUES(password);
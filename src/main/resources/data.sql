-- Seed Roles
INSERT INTO roles (name) VALUES ('ROLE_ADMIN') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO roles (name) VALUES ('ROLE_TRAINER') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO roles (name) VALUES ('ROLE_STUDENT') ON DUPLICATE KEY UPDATE name=name;

-- Seed Default Admin User (password: admin123)
INSERT INTO users (name, email, password, mobile_number, is_active) 
VALUES ('System Admin', 'admin@stms.com', '$2a$10$8y55Veq.sW6lqC/T7nEwP.fV1/2aLd4zD44M7Yt7Q0N5r8n6x11y.', '9999999999', TRUE)
ON DUPLICATE KEY UPDATE email=email;

-- Map Admin User to ROLE_ADMIN
INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email = 'admin@stms.com' AND r.name = 'ROLE_ADMIN'
ON DUPLICATE KEY UPDATE user_id=user_id;

-- Seed Courses
INSERT INTO courses (course_name, description, duration_weeks, fees, is_active) 
VALUES ('Java Full Stack Developer', 'Comprehensive Java, Spring Boot, Angular/React, and MySQL course.', 24, 45000.00, TRUE)
ON DUPLICATE KEY UPDATE course_name=course_name;

INSERT INTO courses (course_name, description, duration_weeks, fees, is_active) 
VALUES ('Python Data Science', 'Python programming, pandas, numpy, scikit-learn, and Machine Learning.', 16, 35000.00, TRUE)
ON DUPLICATE KEY UPDATE course_name=course_name;


-- Create users table
CREATE TABLE tbl_users (
  id BIGINT UNSIGNED PRIMARY KEY AUTO_INCREMENT,
  user_id VARCHAR(50) NOT NULL UNIQUE,
  email_id VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(72) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create plans table
CREATE TABLE tbl_plans (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(20) NOT NULL UNIQUE,
  limit_per_hour BIGINT NOT NULL UNIQUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create user_plan_mappings table
CREATE TABLE tbl_user_plan_mappings (
  id BIGINT UNSIGNED PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT UNSIGNED NOT NULL,
  plan_id BIGINT NOT NULL,
  is_active TINYINT(1) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES tbl_users (id),
  FOREIGN KEY (plan_id) REFERENCES tbl_plans (id)
);

-- Insert sample plans
INSERT INTO tbl_plans (id, name, limit_per_hour) VALUES (1, 'Basic', 5);
INSERT INTO tbl_plans (id, name, limit_per_hour) VALUES (2, 'Pro', 10);
INSERT INTO tbl_plans (id, name, limit_per_hour) VALUES (3, 'Enterprise', 15);

-- Insert sample users
INSERT INTO tbl_users (id, user_id, email_id, password) VALUES (1, 'user1', 'user1@example.com', '$2a$10$6g6JZgrgnl9VoR0TqNkYVO5xe7vd13qOXTEm7rHuYiFFbaPsfuOiy');
INSERT INTO tbl_users (id, user_id, email_id, password) VALUES (2, 'user2', 'user2@example.com', '$2a$10$6g6JZgrgnl9VoR0TqNkYVO5xe7vd13qOXTEm7rHuYiFFbaPsfuOiy');
INSERT INTO tbl_users (id, user_id, email_id, password) VALUES (3, 'user3', 'user3@example.com', '$2a$10$6g6JZgrgnl9VoR0TqNkYVO5xe7vd13qOXTEm7rHuYiFFbaPsfuOiy');

-- Assign plans to users
INSERT INTO tbl_user_plan_mappings (id, user_id, plan_id, is_active)
SELECT 1, u.id, p.id, 1 FROM tbl_users u, tbl_plans p WHERE u.email_id = 'user1@example.com' AND p.name = 'Basic';
INSERT INTO tbl_user_plan_mappings (id, user_id, plan_id, is_active)
SELECT 2, u.id, p.id, 1 FROM tbl_users u, tbl_plans p WHERE u.email_id = 'user2@example.com' AND p.name = 'Pro';
INSERT INTO tbl_user_plan_mappings (id, user_id, plan_id, is_active)
SELECT 3, u.id, p.id, 1 FROM tbl_users u, tbl_plans p WHERE u.email_id = 'user3@example.com' AND p.name = 'Enterprise';
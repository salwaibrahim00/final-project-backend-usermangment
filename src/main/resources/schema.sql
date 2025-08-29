DROP TABLE IF EXISTS user_password_policy;
DROP TABLE IF EXISTS audit_log;
DROP TABLE IF EXISTS password_policy;
DROP TABLE IF EXISTS user;

CREATE TABLE user(
    user_id BIGINT NOT NULL AUTO_INCREMENT,
    username varchar(60) NOT NULL,
    email varchar(128) NOT NULL,
    department varchar(60),
    role varchar(60),
    created_date DATETIME,
    user_is_active BOOLEAN,
    PRIMARY KEY (user_id)
);

CREATE TABLE password_policy(
    policy_id BIGINT NOT NULL AUTO_INCREMENT,
    policy_name varchar(128) NOT NULL,
    min_length INT,
    require_upper BOOLEAN,
    require_special BOOLEAN,
    max_age_days INT,
    policy_is_active BOOLEAN,
    PRIMARY KEY (policy_id)
);

CREATE TABLE audit_log(
    audit_id BIGINT NOT NULL AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    action_type varchar(128),
    timestamp DATETIME,
    ip_address varchar(45),
    success BOOLEAN,
    PRIMARY KEY (audit_id),
    FOREIGN KEY (user_id) REFERENCES user(user_id) ON DELETE CASCADE
);

CREATE TABLE user_password_policy(
    user_id BIGINT NOT NULL,
    policy_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, policy_id),
    FOREIGN KEY (user_id) REFERENCES user(user_id) ON DELETE CASCADE,
    FOREIGN KEY (policy_id) REFERENCES password_policy(policy_id) ON DELETE CASCADE
);

-- Sample data for testing
INSERT INTO password_policy (policy_name, min_length, require_upper, require_special, max_age_days, policy_is_active) VALUES 
('Basic Policy', 8, false, false, 90, true),
('Standard Policy', 10, true, false, 60, true),
('Strong Policy', 12, true, true, 30, true),
('Enterprise Policy', 15, true, true, 21, true);

INSERT INTO user (username, email, department, role, created_date, user_is_active) VALUES 
('john.doe', 'john.doe@company.com', 'IT', 'Administrator', '2024-01-15 09:00:00', true),
('jane.smith', 'jane.smith@company.com', 'HR', 'Manager', '2024-02-01 10:30:00', true),
('mike.wilson', 'mike.wilson@company.com', 'Finance', 'Analyst', '2024-02-15 14:00:00', true);

INSERT INTO user_password_policy (user_id, policy_id) VALUES 
(1, 4), (2, 3), (3, 2);

INSERT INTO audit_log (user_id, action_type, timestamp, ip_address, success) VALUES 
(1, 'LOGIN', '2024-08-27 08:00:00', '192.168.1.100', true),
(2, 'LOGIN', '2024-08-27 09:00:00', '192.168.1.101', true),
(3, 'PASSWORD_RESET', '2024-08-27 10:30:00', '192.168.1.102', true);
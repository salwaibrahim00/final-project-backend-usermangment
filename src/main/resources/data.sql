-- Password Policy Data
INSERT INTO password_policy (policy_name, min_length, require_upper, require_special, max_age_days, policy_is_active) VALUES ('Basic Policy', 8, false, false, 90, true);
INSERT INTO password_policy (policy_name, min_length, require_upper, require_special, max_age_days, policy_is_active) VALUES ('Standard Policy', 10, true, false, 60, true);
INSERT INTO password_policy (policy_name, min_length, require_upper, require_special, max_age_days, policy_is_active) VALUES ('Strong Policy', 12, true, true, 30, true);
INSERT INTO password_policy (policy_name, min_length, require_upper, require_special, max_age_days, policy_is_active) VALUES ('Enterprise Policy', 15, true, true, 21, true);
INSERT INTO password_policy (policy_name, min_length, require_upper, require_special, max_age_days, policy_is_active) VALUES ('Legacy Policy', 6, false, false, 180, false);

-- User Data
INSERT INTO user (username, email, department, role, created_date, user_is_active) VALUES ('john.doe', 'john.doe@company.com', 'IT', 'Administrator', '2024-01-15 09:00:00', true);
INSERT INTO user (username, email, department, role, created_date, user_is_active) VALUES ('jane.smith', 'jane.smith@company.com', 'HR', 'Manager', '2024-02-01 10:30:00', true);
INSERT INTO user (username, email, department, role, created_date, user_is_active) VALUES ('mike.wilson', 'mike.wilson@company.com', 'Finance', 'Analyst', '2024-02-15 14:00:00', true);
INSERT INTO user (username, email, department, role, created_date, user_is_active) VALUES ('sarah.johnson', 'sarah.johnson@company.com', 'Marketing', 'Coordinator', '2024-03-01 11:15:00', true);
INSERT INTO user (username, email, department, role, created_date, user_is_active) VALUES ('david.brown', 'david.brown@company.com', 'IT', 'Developer', '2024-03-10 08:45:00', true);
INSERT INTO user (username, email, department, role, created_date, user_is_active) VALUES ('lisa.garcia', 'lisa.garcia@company.com', 'Sales', 'Representative', '2024-03-20 13:20:00', false);

-- User Password Policy Assignments
INSERT INTO user_password_policy (user_id, policy_id) VALUES (1, 4);
INSERT INTO user_password_policy (user_id, policy_id) VALUES (2, 3);
INSERT INTO user_password_policy (user_id, policy_id) VALUES (3, 2);
INSERT INTO user_password_policy (user_id, policy_id) VALUES (4, 2);
INSERT INTO user_password_policy (user_id, policy_id) VALUES (5, 3);
INSERT INTO user_password_policy (user_id, policy_id) VALUES (6, 1);

-- Audit Log Data
INSERT INTO audit_log (user_id, action_type, timestamp, ip_address, success) VALUES (1, 'LOGIN', '2024-08-27 08:00:00', '192.168.1.100', true);
INSERT INTO audit_log (user_id, action_type, timestamp, ip_address, success) VALUES (1, 'PASSWORD_CHANGE', '2024-08-27 08:15:00', '192.168.1.100', true);
INSERT INTO audit_log (user_id, action_type, timestamp, ip_address, success) VALUES (2, 'LOGIN', '2024-08-27 09:00:00', '192.168.1.101', true);
INSERT INTO audit_log (user_id, action_type, timestamp, ip_address, success) VALUES (3, 'LOGIN_FAILED', '2024-08-27 09:30:00', '192.168.1.102', false);
INSERT INTO audit_log (user_id, action_type, timestamp, ip_address, success) VALUES (3, 'LOGIN', '2024-08-27 09:35:00', '192.168.1.102', true);
INSERT INTO audit_log (user_id, action_type, timestamp, ip_address, success) VALUES (4, 'LOGOUT', '2024-08-27 10:00:00', '192.168.1.103', true);
INSERT INTO audit_log (user_id, action_type, timestamp, ip_address, success) VALUES (5, 'PASSWORD_RESET', '2024-08-27 10:30:00', '192.168.1.104', true);
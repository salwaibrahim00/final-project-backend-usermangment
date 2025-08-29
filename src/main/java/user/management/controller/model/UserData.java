package user.management.controller.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import user.management.entity.AuditLog;
import user.management.entity.PasswordPolicy;
import user.management.entity.User;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserData {
    private Long userId;
    private String username;
    private String email;
    private String department;
    private String role;
    private LocalDateTime createdDate;
    private Boolean userIsActive;
    private Set<AuditLogData> auditLogs = new HashSet<>();
    
    public UserData(User user) {
        this.userId = user.getUserId();
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.department = user.getDepartment();
        this.role = user.getRole();
        this.createdDate = user.getCreatedDate();
        this.userIsActive = user.getUserIsActive();
        
        for(AuditLog auditLog : user.getAuditLogs()) {
            this.auditLogs.add(new AuditLogData(auditLog));
        }
    }
    
    public UserData(Long userId, String username, String email, String department, 
                   String role, LocalDateTime createdDate, Boolean userIsActive) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.department = department;
        this.role = role;
        this.createdDate = createdDate;
        this.userIsActive = userIsActive;
    }
    
    public User toUser() {
        User user = new User();
        user.setUserId(userId);
        user.setUsername(username);
        user.setEmail(email);
        user.setDepartment(department);
        user.setRole(role);
        user.setCreatedDate(createdDate);
        user.setUserIsActive(userIsActive);
        
        for (AuditLogData auditLogData : auditLogs) {
            user.getAuditLogs().add(auditLogData.toAuditLog());
        }
        return user;
    }
    
    @Data
    @NoArgsConstructor
    public class AuditLogData {
        private Long auditId;
        private String actionType;
        private LocalDateTime timestamp;
        private String ipAddress;
        private Boolean success;
        
        public AuditLogData(AuditLog auditLog) {
            this.auditId = auditLog.getAuditId();
            this.actionType = auditLog.getActionType();
            this.timestamp = auditLog.getTimestamp();
            this.ipAddress = auditLog.getIpAddress();
            this.success = auditLog.getSuccess();
        }
        
        public AuditLog toAuditLog() {
            AuditLog auditLog = new AuditLog();
            auditLog.setAuditId(auditId);
            auditLog.setActionType(actionType);
            auditLog.setTimestamp(timestamp);
            auditLog.setIpAddress(ipAddress);
            auditLog.setSuccess(success);
            return auditLog;
        }
    }
    
    @Data
    @NoArgsConstructor
    public class PasswordPolicyData {
        private Long policyId;
        private String policyName;
        private Integer minLength;
        private Boolean requireUpper;
        private Boolean requireSpecial;
        private Integer maxAgeDays;
        private Boolean policyIsActive;
        
        public PasswordPolicyData(PasswordPolicy passwordPolicy) {
            this.policyId = passwordPolicy.getPolicyId();
            this.policyName = passwordPolicy.getPolicyName();
            this.minLength = passwordPolicy.getMinLength();
            this.requireUpper = passwordPolicy.getRequireUpper();
            this.requireSpecial = passwordPolicy.getRequireSpecial();
            this.maxAgeDays = passwordPolicy.getMaxAgeDays();
            this.policyIsActive = passwordPolicy.getPolicyIsActive();
        }
        
        public PasswordPolicy toPasswordPolicy() {
            PasswordPolicy passwordPolicy = new PasswordPolicy();
            passwordPolicy.setPolicyId(policyId);
            passwordPolicy.setPolicyName(policyName);
            passwordPolicy.setMinLength(minLength);
            passwordPolicy.setRequireUpper(requireUpper);
            passwordPolicy.setRequireSpecial(requireSpecial);
            passwordPolicy.setMaxAgeDays(maxAgeDays);
            passwordPolicy.setPolicyIsActive(policyIsActive);
            return passwordPolicy;
        }
    }
}
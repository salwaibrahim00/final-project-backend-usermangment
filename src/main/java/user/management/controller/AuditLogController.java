package user.management.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import user.management.entity.AuditLog;
import user.management.service.AuditLogService;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/user_management")
@Slf4j
public class AuditLogController {
    
    @Autowired
    private AuditLogService auditLogService;
    
    @GetMapping("/audit-log")
    public List<AuditLog> getAllAuditLogs() {
        log.info("Retrieving all audit logs");
        return auditLogService.getAllAuditLogs();
    }
}
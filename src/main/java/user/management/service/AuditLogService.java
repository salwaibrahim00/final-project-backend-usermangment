package user.management.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import user.management.dao.AuditLogDao;
import user.management.entity.AuditLog;

@Service
public class AuditLogService {

    @Autowired
    private AuditLogDao auditLogDao;

    @Transactional(readOnly = true)
    public List<AuditLog> getAllAuditLogs() {
        return auditLogDao.findAll();
    }
}
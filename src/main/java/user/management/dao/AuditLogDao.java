package user.management.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import user.management.entity.AuditLog;

public interface AuditLogDao extends JpaRepository<AuditLog, Long> {
}
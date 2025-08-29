package user.management.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import user.management.entity.PasswordPolicy;

@Repository
public interface PasswordPolicyRepository extends JpaRepository<PasswordPolicy, Long> {
}

package user.management.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import user.management.entity.User;

public interface UserDao extends JpaRepository<User, Long> {

}
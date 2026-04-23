package User.Service.Task_18.repository;

import User.Service.Task_18.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}


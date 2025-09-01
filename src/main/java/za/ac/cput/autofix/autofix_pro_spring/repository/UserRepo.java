package za.ac.cput.autofix.autofix_pro_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.autofix.autofix_pro_spring.domain.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
}

package pe.com.birdcare.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.com.birdcare.auth.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
}

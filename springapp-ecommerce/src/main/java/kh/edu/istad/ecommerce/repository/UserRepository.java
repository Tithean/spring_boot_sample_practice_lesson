package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);
    Optional<User> findByUsername(String username);
    List<User> findByFullName(String fullName);
    Optional<User> findByUsernameAndPassword(String username, String password);
}

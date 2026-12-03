package kh.edu.istad.bo2m2restapi.repository;
import kh.edu.istad.bo2m2restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository
        extends JpaRepository<User, UUID> {

    boolean existsByUsername(String username);
}
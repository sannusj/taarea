package co.edu.usco.springBoot_securityMemory.repository;

import co.edu.usco.springBoot_securityMemory.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}

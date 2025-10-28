package co.edu.usco.springBoot_securityMemory.repository;

import co.edu.usco.springBoot_securityMemory.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}

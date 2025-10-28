package co.edu.usco.springBoot_securityMemory.init;

import co.edu.usco.springBoot_securityMemory.model.Item;
import co.edu.usco.springBoot_securityMemory.model.Role;
import co.edu.usco.springBoot_securityMemory.model.User;
import co.edu.usco.springBoot_securityMemory.repository.ItemRepository;
import co.edu.usco.springBoot_securityMemory.repository.RoleRepository;
import co.edu.usco.springBoot_securityMemory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements ApplicationRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(ApplicationArguments args) throws Exception {

        // --- Crear roles si no existen ---
        if (roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
            roleRepository.save(new Role("ROLE_ADMIN"));
        }
        if (roleRepository.findByName("ROLE_USER").isEmpty()) {
            roleRepository.save(new Role("ROLE_USER"));
        }
        if (roleRepository.findByName("ROLE_EDITOR").isEmpty()) {
            roleRepository.save(new Role("ROLE_EDITOR"));
        }
        if (roleRepository.findByName("ROLE_CREATOR").isEmpty()) {
            roleRepository.save(new Role("ROLE_CREATOR"));
        }

        // --- Crear usuarios por defecto ---
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User("admin", passwordEncoder.encode("admin123"));
            Role adminRole = roleRepository.findByName("ROLE_ADMIN").get();
            admin.getRoles().add(adminRole);
            userRepository.save(admin);
        }

        if (userRepository.findByUsername("user").isEmpty()) {
            User user = new User("user", passwordEncoder.encode("user123"));
            Role userRole = roleRepository.findByName("ROLE_USER").get();
            user.getRoles().add(userRole);
            userRepository.save(user);
        }

        if (userRepository.findByUsername("editor").isEmpty()) {
            User editor = new User("editor", passwordEncoder.encode("editor123"));
            Role editorRole = roleRepository.findByName("ROLE_EDITOR").get();
            editor.getRoles().add(editorRole);
            userRepository.save(editor);
        }

        if (userRepository.findByUsername("creator").isEmpty()) {
            User creator = new User("creator", passwordEncoder.encode("creator123"));
            Role creatorRole = roleRepository.findByName("ROLE_CREATOR").get();
            creator.getRoles().add(creatorRole);
            userRepository.save(creator);
        }

        // --- Crear ítems de ejemplo si la tabla está vacía ---
        if (itemRepository.count() == 0) {
            itemRepository.save(new Item("Item A", "Description A"));
            itemRepository.save(new Item("Item B", "Description B"));
        }
    }
}

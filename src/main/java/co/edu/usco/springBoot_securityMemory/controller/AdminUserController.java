package co.edu.usco.springBoot_securityMemory.controller;

import co.edu.usco.springBoot_securityMemory.model.Role;
import co.edu.usco.springBoot_securityMemory.model.User;
import co.edu.usco.springBoot_securityMemory.repository.RoleRepository;
import co.edu.usco.springBoot_securityMemory.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminUserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/users")
    public String listUsers(Model model) {
        List<User> users = userRepository.findAll();
        model.addAttribute("users", users);
        return "admin/users";
    }

    @GetMapping("/users/new")
    public String newUserForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("roles", roleRepository.findAll());
        return "admin/user-form";
    }

    @PostMapping("/users")
    @Transactional
    public String saveUser(@RequestParam(required = false) Long id,
                           @RequestParam String username,
                           @RequestParam(required = false) String password,
                           @RequestParam String role,
                           @RequestParam(required = false, defaultValue = "false") boolean enabled,
                           Model model) {
        Optional<User> existing = userRepository.findByUsername(username);
        if (id == null) {
            if (existing.isPresent()) {
                model.addAttribute("error", "El usuario ya existe");
                model.addAttribute("roles", roleRepository.findAll());
                model.addAttribute("user", new User(username, ""));
                return "admin/user-form";
            }
            User user = new User();
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            user.setEnabled(enabled);
            user.getRoles().clear();
            Role roleEntity = roleRepository.findByName(role).orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
            user.getRoles().add(roleEntity);
            userRepository.save(user);
        } else {
            User user = userRepository.findById(id).orElseThrow();
            if (!user.getUsername().equals(username) && userRepository.findByUsername(username).isPresent()) {
                model.addAttribute("error", "El usuario ya existe");
                model.addAttribute("roles", roleRepository.findAll());
                model.addAttribute("user", user);
                return "admin/user-form";
            }
            user.setUsername(username);
            if (password != null && !password.isBlank()) {
                user.setPassword(passwordEncoder.encode(password));
            }
            user.setEnabled(enabled);
            user.getRoles().clear();
            Role roleEntity = roleRepository.findByName(role).orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
            user.getRoles().add(roleEntity);
            userRepository.save(user);
        }
        return "redirect:/admin/users";
    }

    @GetMapping("/users/edit/{id}")
    public String editUserForm(@PathVariable Long id, Model model) {
        User user = userRepository.findById(id).orElseThrow();
        model.addAttribute("user", user);
        model.addAttribute("roles", roleRepository.findAll());
        return "admin/user-form";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "redirect:/admin/users";
    }
}

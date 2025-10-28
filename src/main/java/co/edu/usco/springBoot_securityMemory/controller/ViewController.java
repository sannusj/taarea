package co.edu.usco.springBoot_securityMemory.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/")
    public String root(Authentication authentication) {
        if (authentication == null) {
            return "login";
        }

        for (GrantedAuthority authority : authentication.getAuthorities()) {
            String role = authority.getAuthority();
            if ("ROLE_ADMIN".equals(role)) {
                return "redirect:/admin/home";
            } else if ("ROLE_CREATOR".equals(role)) {
                return "redirect:/creator/home";
            } else if ("ROLE_EDITOR".equals(role)) {
                return "redirect:/editor/home";
            } else if ("ROLE_USER".equals(role)) {
                return "redirect:/user/home";
            }
        }

        return "redirect:/login";
    }
}

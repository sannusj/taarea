package co.edu.usco.springBoot_securityMemory.controller;

import co.edu.usco.springBoot_securityMemory.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private ItemRepository itemRepository;

    @GetMapping("/home")
    public String home(Principal principal, Model model) {
        model.addAttribute("username", principal.getName());
        return "user/home";
    }

    @GetMapping("/items")
    public String listItems(Model model) {
        model.addAttribute("items", itemRepository.findAll());
        return "user/items";
    }
}
// src/main/java/co/edu/usco/springBoot_securityMemory/controller/AdminController.java
package co.edu.usco.springBoot_securityMemory.controller;

import co.edu.usco.springBoot_securityMemory.model.Item;
import co.edu.usco.springBoot_securityMemory.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ItemRepository itemRepository;

    @GetMapping("/home")
    public String home(Principal principal, Model model) {
        model.addAttribute("username", principal.getName());
        return "admin/home";
    }

    @GetMapping("/items")
    public String listItems(Model model) {
        model.addAttribute("items", itemRepository.findAll());
        return "admin/items";
    }

    @GetMapping("/items/new")
    public String newItemForm(Model model) {
        model.addAttribute("item", new Item());
        return "admin/item-form";
    }

    @PostMapping("/items")
    public String saveItem(@ModelAttribute Item item) {
        itemRepository.save(item);
        return "redirect:/admin/items";
    }

    @GetMapping("/items/edit/{id}")
    public String editItem(@PathVariable Long id, Model model) {
        Item item = itemRepository.findById(id).orElseThrow();
        model.addAttribute("item", item);
        return "admin/item-form";
    }

    @PostMapping("/items/update/{id}")
    public String updateItem(@PathVariable Long id, @ModelAttribute Item updatedItem) {
        Item existingItem = itemRepository.findById(id).orElseThrow();
        existingItem.setName(updatedItem.getName());
        existingItem.setDescription(updatedItem.getDescription());
        existingItem.setPrice(updatedItem.getPrice());
        existingItem.setStock(updatedItem.getStock());
        itemRepository.save(existingItem);
        return "redirect:/admin/items";
    }

    @GetMapping("/items/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemRepository.deleteById(id);
        return "redirect:/admin/items";
    }
}

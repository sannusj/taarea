package co.edu.usco.springBoot_securityMemory.controller;

import co.edu.usco.springBoot_securityMemory.model.Item;
import co.edu.usco.springBoot_securityMemory.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/creator")
public class CreatorController {

    @Autowired
    private ItemRepository itemRepository;

    @GetMapping("/home")
    public String home(java.security.Principal principal, Model model) {
        model.addAttribute("username", principal.getName());
        return "creator/home";
    }

    @GetMapping("/items")
    public String listItems(Model model) {
        model.addAttribute("items", itemRepository.findAll());
        return "creator/items";
    }

    @GetMapping("/items/new")
    public String newItemForm(Model model) {
        model.addAttribute("item", new Item());
        return "creator/item-form";
    }

    @PostMapping("/items")
    public String saveItem(@ModelAttribute Item item) {
        itemRepository.save(item);
        return "redirect:/creator/items";
    }

    @GetMapping("/items/edit/{id}")
    public String editItemForm(@PathVariable Long id, Model model) {
        Item item = itemRepository.findById(id).orElseThrow();
        model.addAttribute("item", item);
        return "creator/item-form";
    }

    @PostMapping("/items/update/{id}")
    public String updateItem(@PathVariable Long id, @ModelAttribute Item updatedItem) {
        Item existing = itemRepository.findById(id).orElseThrow();
        existing.setName(updatedItem.getName());
        existing.setDescription(updatedItem.getDescription());
        existing.setPrice(updatedItem.getPrice());
        existing.setStock(updatedItem.getStock());
        itemRepository.save(existing);
        return "redirect:/creator/items";
    }

    @GetMapping("/items/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        itemRepository.deleteById(id);
        return "redirect:/creator/items";
    }
}

package com.example.demo.controller;

import com.example.demo.model.Contact;
import com.example.demo.repository.ContactRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class ContactPageController {

    private final ContactRepository repository;

    public ContactPageController(ContactRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/add-contact")
    public String showForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "add-contact";
    }

    @PostMapping("/contacts/add")
    public String saveContact(@ModelAttribute Contact contact) {
        repository.save(contact);
        return "redirect:/contacts";
    }
}

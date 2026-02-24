package com.sujalGrade.thymeleaf_learn.Controller;


import com.sujalGrade.thymeleaf_learn.model.Contact;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ContactController {

    @GetMapping("contact-form")
    public String showContactForm(Model model){
        model.addAttribute("contact", new Contact()); // use this as an th:object="${contact}"
        return "contact-form";
    }

    @PostMapping("/contacts")
    public String saveContact(@ModelAttribute("contact") Contact contact){
        // share this model with service layer.
        System.out.println("Name" + contact.getName());
        System.out.println("Phone" + contact.getPhone());
        System.out.println("Email" + contact.getEmail());
        return "contact-list";
    }

}

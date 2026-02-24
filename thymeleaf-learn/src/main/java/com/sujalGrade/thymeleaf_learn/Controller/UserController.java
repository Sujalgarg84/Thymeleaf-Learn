package com.sujalGrade.thymeleaf_learn.Controller;

import com.sujalGrade.thymeleaf_learn.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {

    // handle method to handle variable-expression request.

    @GetMapping("variable-expression")
    public String variableExpression(Model model) {
        User user = new User("Sujal", "sujal@gmail.com", "ADMIN", "male");
        model.addAttribute("user", user);
        return "variable-expression";

    }

    // handle method to handle selection expression

    @GetMapping("selection-expression")
    public String selectionExpression(Model model){
        // first create USER Model Object.
        User user = new User("vijal", "sujal@gmail.com", "ADMIN", "male");
        model.addAttribute("change", user);
        return "selection-expression";
    }

    // handle method to handle message expression

    @GetMapping("message-expression")
    public String messageExpression(Model model){
        return "message-expression";
    }

    // handle message-expression
    @GetMapping("message")
    public String messageexpresson(Model model){
        return "message";
    }

    // handle link expression

    @GetMapping("link-expression")
    public String linkExpression(){
        return "link-expression";
    }

    // handle link expression through the 'id' parameter.

    @GetMapping("new-Link-Expression")
    public String newLink(Model model){
        model.addAttribute("id",1);
        return "new-Link-Expression";
    }

    // handler method to handle fragment expression
    @GetMapping("fragment-expression")
    public String fragmentExpression(){

        return "fragment-expression";
    }

    // handler method to handle th:each loop

    @GetMapping("/users")
    public String users(Model model){
        User admin = new User("Admin", "admin12@gmail.com", "admin", "male");
        User sujal = new User("Sujal", "sujal12@gmail.com", "USER", "male");
        User vidhi = new User("Vidhi", "vidhi12@gmail.com", "USER", "female");
        List<User> users = new ArrayList<>();
        users.add(admin);
        users.add(sujal);
        users.add(vidhi);
        model.addAttribute("users", users);
        return "users";
    }

}


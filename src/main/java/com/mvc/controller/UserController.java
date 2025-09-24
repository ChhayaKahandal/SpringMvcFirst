package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mvc.model.User;

@Controller
public class UserController {
	@GetMapping("/user")
    public String getUser(Model model) {
        User user = new User("Alice", 25);
        model.addAttribute("user", user); // add object to model
        return "user"; // resolves to /WEB-INF/views/user.jsp
    }

}

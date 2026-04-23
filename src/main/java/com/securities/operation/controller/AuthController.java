package com.securities.operation.controller;

import com.securities.operation.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           Model model) {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Пароли не совпадают");
            return "register";
        }

        if (username.length() < 3) {
            model.addAttribute("error", "Логин должен быть не менее 3 символов");
            return "register";
        }

        if (password.length() < 3) {
            model.addAttribute("error", "Пароль должен быть не менее 3 символов");
            return "register";
        }

        boolean success = userService.registerUser(username, password);

        if (!success) {
            model.addAttribute("error", "Пользователь с таким логином уже существует");
            return "register";
        }

        return "redirect:/login?registered";
    }
}
package com.example.demo.controller;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login.html";
    }
    @GetMapping("/chats.html")
    public String chatsPage() {
        return "chats"; // بدون .html لو بتستخدم Thymeleaf
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register.html";
    }

    @PostMapping("/register")
    public String register(@Valid RegisterRequest request, Model model)
    {
        System.out.println(request.getUsername());
        try
        {
            userService.register(request.getUsername(), request.getPassword(), request.getEmail());

            return "redirect:/login";
        } catch (Exception e)
        {
            model.addAttribute("error", e.getMessage());
            System.out.println(e.getMessage());
            return "register.html";
        }
    }

    @GetMapping("/chat")
    public String chatPage() {
        return "chat.html";
    }
}

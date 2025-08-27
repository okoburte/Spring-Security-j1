package fr.diginamic.springsecurity.controlleur;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginControlleur {
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}

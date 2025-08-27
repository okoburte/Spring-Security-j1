package fr.diginamic.springsecurity.controlleur;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageControlleur {
    @GetMapping("/register")
    public String createUserPage() {
        return "register";
    }

    @GetMapping("/add-article")
    public String addArticle(){
        return "add-article";
    }
}

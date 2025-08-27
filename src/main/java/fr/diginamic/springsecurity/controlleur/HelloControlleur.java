package fr.diginamic.springsecurity.controlleur;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloControlleur {
    @GetMapping("/public")
    public String publicHello() {
        return "Hello World !";
    }
    @GetMapping("/private")
    public String privateHello() {
        return "Hello Darling !";
    }
}

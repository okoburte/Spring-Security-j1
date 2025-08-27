package fr.diginamic.springsecurity.controlleur;

import fr.diginamic.springsecurity.UserApp;
import fr.diginamic.springsecurity.repositories.UserAppRepository;
import fr.diginamic.springsecurity.service.CustomerUserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserAppControlleur {
    private CustomerUserDetailsService customerUserDetailsService;

    public UserAppControlleur(CustomerUserDetailsService customerUserDetailsService) {
        this.customerUserDetailsService = customerUserDetailsService;
    }

    @PostMapping(path = "/register")
    public String registerUser(@ModelAttribute UserApp userApp) {
        customerUserDetailsService.createUser(userApp.getEmail(), userApp.getPassword());
        return "User registered successfully";
    }
}

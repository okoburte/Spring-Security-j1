package fr.diginamic.springsecurity.controlleur;

import fr.diginamic.springsecurity.repositories.UserAppRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserAppControlleur {
    private UserAppRepository userAppRepository;

    public UserAppControlleur(UserAppRepository userAppRepository) {
        this.userAppRepository = userAppRepository;
    }

    @GetMapping
    public String getUser() {
        return userAppRepository.findAll().toString();
    }
}

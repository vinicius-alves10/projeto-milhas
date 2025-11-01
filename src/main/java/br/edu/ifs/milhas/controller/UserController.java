package br.edu.ifs.milhas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import br.edu.ifs.milhas.entity.UserEntity;
import br.edu.ifs.milhas.service.UserService;
import java.security.Principal;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/me")
    public UserEntity me(Principal principal) {
        if (principal == null) return null;
        String email = principal.getName();
        return userService.findByEmail(email).orElse(null);
    }

    @PutMapping("/profile")
    public UserEntity updateProfile(@RequestBody UserEntity update, Principal principal) {
        var opt = userService.findByEmail(principal.getName());
        if (opt.isEmpty()) return null;
        var user = opt.get();
        user.setName(update.getName() != null ? update.getName() : user.getName());
        return userService.register(user);
    }
}

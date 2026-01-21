package com.example.Bus.Controller;

import com.example.Bus.Entity.User;
import com.example.Bus.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {
    @Autowired
    UserService s;

    @PostMapping("/register")
    public User r(@RequestBody User u){ return s.register(u); }

    @PostMapping("/login")
    public User l(@RequestBody User u){
        return s.login(u.getEmail(),u.getPassword());
    }
}

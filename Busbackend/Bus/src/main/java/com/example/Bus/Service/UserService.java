package com.example.Bus.Service;

import com.example.Bus.Entity.User;
import com.example.Bus.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepo repo;

    public User register(User u){
        u.setRole("USER");
        return repo.save(u);
    }

    public User login(String e,String p){
        User u=repo.findByEmail(e);
        return (u!=null && u.getPassword().equals(p))?u:null;
    }
}

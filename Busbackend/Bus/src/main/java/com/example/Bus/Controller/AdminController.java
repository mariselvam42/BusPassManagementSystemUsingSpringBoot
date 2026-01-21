package com.example.Bus.Controller;

import com.example.Bus.Entity.BusPass;
import com.example.Bus.Service.BussPassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {
    @Autowired
    BussPassService s;

    @GetMapping("/pending")
    public List<BusPass> p(){ return s.pending(); }

    @PutMapping("/approve/{id}")
    public void a(@PathVariable Long id){ s.approve(id); }

    @PutMapping("/reject/{id}")
    public void r(@PathVariable Long id){ s.reject(id); }
}

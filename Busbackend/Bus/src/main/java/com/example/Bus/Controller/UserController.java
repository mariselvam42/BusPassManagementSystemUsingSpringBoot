package com.example.Bus.Controller;

import com.example.Bus.DTO.ApplyPassDTO;
import com.example.Bus.DTO.ApplyPassRequest;
import com.example.Bus.Entity.BusPass;
import com.example.Bus.Service.BussPassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class UserController {

    @Autowired BussPassService service;

    @PostMapping("/apply")
    public BusPass apply(@RequestBody ApplyPassRequest req){
        return service.apply(req);
    }
}

package com.example.Bus.Service;

import com.example.Bus.DTO.ApplyPassRequest;
import com.example.Bus.Entity.BusPass;
import com.example.Bus.Entity.User;
import com.example.Bus.Repository.BusPassRepo;
import com.example.Bus.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BussPassService {

        @Autowired BusPassRepo passRepo;
        @Autowired UserRepo userRepo;
        @Autowired EmailService mail;

    public BusPass apply(ApplyPassRequest req){

        User u = userRepo.findByEmail(req.getEmail());
        if(u == null)
            throw new RuntimeException("User not found");

        if(passRepo.existsByUserIdAndStatus(u.getId(),"PENDING"))
            throw new RuntimeException("Already pending");

        BusPass p = new BusPass();
        p.setRoute(req.getRoute());
        p.setStartDate(req.getStartDate());
        p.setEndDate(req.getEndDate());
        p.setStatus("PENDING");
        p.setUser(u);

        passRepo.save(p);

        // ✅ USE u.getName(), NOT p.getUser().getName()
        mail.send(
                u.getEmail(),
                "Application Received",
                "Hello " + u.getName() + ", your bus pass request is PENDING."
        );

        return p;
    }

    public List<BusPass> pending(){
            return passRepo.findByStatus("PENDING");
        }

        public void approve(Long id){
            BusPass p = passRepo.findById(id).get();
            p.setStatus("APPROVED");
            passRepo.save(p);

            mail.send(
                    p.getUser().getEmail(),
                    "Approved",
                    "Your bus pass has been APPROVED"
            );
        }

        public void reject(Long id){
            BusPass p = passRepo.findById(id).get();
            p.setStatus("REJECTED");
            passRepo.save(p);

            mail.send(
                    p.getUser().getEmail(),
                    "Rejected",
                    "Your bus pass has been REJECTED"
            );
        }
    }

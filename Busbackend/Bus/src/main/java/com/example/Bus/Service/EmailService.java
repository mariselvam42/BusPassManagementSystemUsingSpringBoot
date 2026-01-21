package com.example.Bus.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Autowired
    JavaMailSender sender;

    public void send(String to,String sub,String msg){
        try{
            SimpleMailMessage m=new SimpleMailMessage();
            m.setTo(to); m.setSubject(sub); m.setText(msg);
            sender.send(m);
        }catch(Exception e){
            System.out.println("Mail failed");
        }
    }
}

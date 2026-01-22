package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.EmailRequest;
import net.engineeringdigest.journalApp.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserMailController {

    @Autowired
    private EmailService emailService;


    @PostMapping("/send-details")
    public String sendUserDetails(@RequestBody EmailRequest request) {
        emailService.sendUserDetailsToUsers(request.getEmails());
        return "Emails sent to users";
    }
}



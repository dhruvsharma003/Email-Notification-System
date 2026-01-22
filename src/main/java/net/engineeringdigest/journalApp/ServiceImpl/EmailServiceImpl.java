package net.engineeringdigest.journalApp.ServiceImpl;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserRepository;
import net.engineeringdigest.journalApp.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void sendUserDetailsToUsers(List<String> emails) {

        List<User> users = userRepository.findByEmailIn(emails);


        for (User user : users) {
            try {
                SimpleMailMessage mail = new SimpleMailMessage();
                mail.setTo(user.getEmail());
                mail.setSubject("Your Details");
                mail.setText(
                        "Name: " + user.getName() + "\n" +
                                "Email: " + user.getEmail() + "\n" +
                                "Role: " + user.getRole()
                );

                javaMailSender.send(mail);

            } catch (Exception e) {
                log.error("Failed to send email to " + user.getEmail(), e);
            }
        }
    }
}

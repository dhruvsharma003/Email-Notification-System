package net.engineeringdigest.journalApp.service;

import java.util.List;

public interface EmailService {
    void sendUserDetailsToUsers(List<String> emails);
}

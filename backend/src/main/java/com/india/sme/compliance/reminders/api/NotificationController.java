package com.india.sme.compliance.reminders.api;

import com.india.sme.compliance.reminders.domain.Notification;
import com.india.sme.compliance.reminders.repo.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationRepository repo;

    @GetMapping
    public List<Notification> mine(Authentication auth) {
        return repo.findTop50ByUsernameOrderByCreatedAtDesc(auth.getName());
    }
}

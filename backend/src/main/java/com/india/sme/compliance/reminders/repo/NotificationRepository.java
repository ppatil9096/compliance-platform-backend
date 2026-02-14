package com.india.sme.compliance.reminders.repo;

import com.india.sme.compliance.reminders.domain.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, String> {
    List<Notification> findTop50ByUsernameOrderByCreatedAtDesc(String username);
}

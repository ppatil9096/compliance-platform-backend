package com.india.sme.compliance.reminders.service;

import com.india.sme.compliance.reminders.domain.Notification;
import com.india.sme.compliance.reminders.repo.NotificationRepository;
import com.india.sme.compliance.tracker.domain.ComplianceItem;
import com.india.sme.compliance.tracker.repo.ComplianceItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ReminderEngine {

    private final ComplianceItemRepository items;
    private final NotificationRepository notifications;

    // MVP: daily check at 9 AM local time. Adjust in production.
    @Scheduled(cron = "0 0 9 * * *")
    public void runDaily() {
        LocalDate today = LocalDate.now();
        // For MVP we just create notifications for items due in next 7 days.
        var dueSoon = items.findByDueDateBetween(today, today.plusDays(7));
        for (ComplianceItem i : dueSoon) {
            if (i.getOwner() == null || i.getOwner().isBlank()) continue;
            Notification n = Notification.builder()
                    .id(UUID.randomUUID().toString())
                    .username(i.getOwner())
                    .message("Reminder: '" + i.getTitle() + "' due on " + i.getDueDate())
                    .read(false)
                    .createdAt(Instant.now())
                    .build();
            notifications.save(n);
        }
    }
}

package com.salon.solan_Booking.repository;

import com.salon.solan_Booking.modal.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}

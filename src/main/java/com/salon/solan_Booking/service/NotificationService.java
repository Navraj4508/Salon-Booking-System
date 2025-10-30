package com.salon.solan_Booking.service;

import com.salon.solan_Booking.modal.Notification;
import com.salon.solan_Booking.payload1.NotificationDTO;

public interface NotificationService {

    Notification sendNotification(NotificationDTO notificationDTO);
}

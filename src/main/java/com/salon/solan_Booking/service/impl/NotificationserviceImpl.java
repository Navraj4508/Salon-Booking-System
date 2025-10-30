package com.salon.solan_Booking.service.impl;

import com.salon.solan_Booking.modal.Notification;
import com.salon.solan_Booking.payload1.NotificationDTO;
import com.salon.solan_Booking.repository.NotificationRepository;
import com.salon.solan_Booking.service.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class NotificationserviceImpl implements NotificationService {

    private NotificationRepository notificationRepository;
    @Override
    public Notification sendNotification(NotificationDTO notificationDTO) {

        Notification notification = new Notification();
        notification.setRecipient(notificationDTO.getRecipient());
        notification.setMessage(notificationDTO.getMessage());

        return notificationRepository.save(notification);
    }
}

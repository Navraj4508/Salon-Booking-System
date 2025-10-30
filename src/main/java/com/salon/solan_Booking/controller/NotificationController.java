package com.salon.solan_Booking.controller;

import com.salon.solan_Booking.modal.Notification;
import com.salon.solan_Booking.payload1.NotificationDTO;
import com.salon.solan_Booking.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class
NotificationController {

    private NotificationService notificationService;

    @PostMapping("/send")
    public Notification sendNotification(@RequestBody NotificationDTO notificationDTO){
        return notificationService.sendNotification(notificationDTO);
    }

}

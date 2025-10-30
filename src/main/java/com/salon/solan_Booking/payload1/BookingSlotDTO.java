package com.salon.solan_Booking.payload1;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingSlotDTO {

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}

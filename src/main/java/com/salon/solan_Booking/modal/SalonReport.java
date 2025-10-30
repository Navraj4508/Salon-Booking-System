package com.salon.solan_Booking.modal;


import lombok.Data;

@Data
public class SalonReport {

    private Long salonId;
    private String salonName;
    private Double totalEarning;
    private Integer totalBookings;
    private Integer cancelledBookings;
    private Double totalRefund;
}

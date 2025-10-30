package com.salon.solan_Booking.payload1;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Data
public class ReviewDTO {

    private String reviewerName;
    private String message;
    private int rating;
    private Long salonId;
}

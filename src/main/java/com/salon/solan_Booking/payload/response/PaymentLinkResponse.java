package com.salon.solan_Booking.payload.response;


import lombok.Data;

@Data
public class PaymentLinkResponse {

    private String payment_link_url;
    private String getPayment_link_id;
}

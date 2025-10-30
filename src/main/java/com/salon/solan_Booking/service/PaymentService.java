package com.salon.solan_Booking.service;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.salon.solan_Booking.modal.PaymentOrder;
import com.salon.solan_Booking.payload.response.PaymentLinkResponse;
import com.salon.solan_Booking.payload.response.PaymentMethod;
import com.salon.solan_Booking.payload1.BookingDTO;
import com.salon.solan_Booking.payload1.UserDTO;
import com.stripe.exception.StripeException;

public interface PaymentService {


    PaymentLinkResponse createOrder(UserDTO userDTO,
                                    BookingDTO bookingDTO,
                                    PaymentMethod paymentMethod) throws RazorpayException, StripeException;

    PaymentOrder getPaymentOrderById(Long id) throws Exception;

    PaymentOrder getPaymentOrderByPaymentId(String paymentId);


    PaymentLink createRazorpayPaymentLink(UserDTO userDTO,
                                          Long amount,
                                          Long orderId) throws RazorpayException;




    Boolean proceedPayment(PaymentOrder paymentOrder,
                           String paymentId,
                           String paymentLinkId) throws RazorpayException;



}

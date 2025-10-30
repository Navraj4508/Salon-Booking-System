package com.salon.solan_Booking.controller;


import com.razorpay.RazorpayException;
import com.salon.solan_Booking.modal.PaymentOrder;
import com.salon.solan_Booking.payload.response.PaymentLinkResponse;
import com.salon.solan_Booking.payload.response.PaymentMethod;
import com.salon.solan_Booking.payload1.BookingDTO;
import com.salon.solan_Booking.payload1.UserDTO;
import com.salon.solan_Booking.service.PaymentService;
import com.stripe.exception.StripeException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;


    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPayment(
            @RequestBody BookingDTO bookingDTO,
            @RequestParam PaymentMethod paymentMethod
            ) throws StripeException, RazorpayException {

        UserDTO userDTO = new UserDTO();
        userDTO.setFullName("Suraj");
        userDTO.setEmail("suraj23@gmail.com");
        userDTO.setId(1L);

        PaymentLinkResponse res = paymentService.createOrder(userDTO,bookingDTO,paymentMethod);

        return ResponseEntity.ok(res);
    }


    @GetMapping("/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentOrderById(
            @PathVariable Long paymentOrderId
    ) throws Exception {


        PaymentOrder res = paymentService.getPaymentOrderById(paymentOrderId);
        return ResponseEntity.ok(res);
    }


    public ResponseEntity<Boolean> proceedPayment(
            @RequestParam String paymentId,
            @RequestParam String paymentLinkId
    ) throws RazorpayException {
        PaymentOrder paymentOrder = paymentService.getPaymentOrderByPaymentId(paymentLinkId);

        Boolean res = paymentService.proceedPayment(paymentOrder,
                paymentId, paymentLinkId);

        return ResponseEntity.ok(res);
    }



}

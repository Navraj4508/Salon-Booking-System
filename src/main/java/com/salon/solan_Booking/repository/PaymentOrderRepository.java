package com.salon.solan_Booking.repository;

import com.salon.solan_Booking.modal.PaymentOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentOrderRepository extends JpaRepository<PaymentOrder,Long> {

    PaymentOrder findByPaymentLinkedId(String paymentLinkId);
}

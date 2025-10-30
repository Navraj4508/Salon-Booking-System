package com.salon.solan_Booking.repository;

import com.salon.solan_Booking.modal.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {

    List<Booking> findByCustomerId(long customerId);

    List<Booking> findBySalonId(Long salonId);
}

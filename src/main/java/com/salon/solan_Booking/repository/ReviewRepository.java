package com.salon.solan_Booking.repository;

import com.salon.solan_Booking.modal.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review,Long> {

    List<Review> findBySalonId(Long salonId);
}

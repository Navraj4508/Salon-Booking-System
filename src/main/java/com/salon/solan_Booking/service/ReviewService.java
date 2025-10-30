package com.salon.solan_Booking.service;

import com.salon.solan_Booking.modal.Review;
import com.salon.solan_Booking.payload1.ReviewDTO;

import java.util.List;

public interface ReviewService {

    Review addReview(ReviewDTO reviewDTO);

    List<Review> getReviewsBySalon(Long salonId);

}

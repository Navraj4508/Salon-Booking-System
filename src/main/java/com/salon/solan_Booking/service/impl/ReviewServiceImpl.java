package com.salon.solan_Booking.service.impl;

import com.salon.solan_Booking.modal.Review;
import com.salon.solan_Booking.modal.Salon;
import com.salon.solan_Booking.payload1.ReviewDTO;
import com.salon.solan_Booking.repository.ReviewRepository;
import com.salon.solan_Booking.repository.SalonRepository;
import com.salon.solan_Booking.service.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    private ReviewRepository reviewRepository;

    private SalonRepository salonRepository;

    @Override
    public Review addReview(ReviewDTO reviewDTO) {

        Salon salon = salonRepository.findById(reviewDTO.getSalonId()).orElseThrow(() -> new RuntimeException("Salon not found"));

        Review review = new Review();
        review.setReviewerName(reviewDTO.getReviewerName());
        review.setMessage(reviewDTO.getMessage());
        review.setRating(reviewDTO.getRating());
        review.setSalon(salon);

        return reviewRepository.save(review);


    }

    @Override
    public List<Review> getReviewsBySalon(Long salonId) {
        return reviewRepository.findBySalonId(salonId);

    }
}

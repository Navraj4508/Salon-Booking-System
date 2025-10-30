package com.salon.solan_Booking.controller;

import com.salon.solan_Booking.modal.Review;
import com.salon.solan_Booking.payload1.ReviewDTO;
import com.salon.solan_Booking.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class ReviewController {

    private ReviewService reviewService;

    @PostMapping("/add")
    public Review addReview(@RequestBody ReviewDTO reviewDTO) {
        return reviewService.addReview(reviewDTO);
    }

    @GetMapping("/salon/{salonId}")
    public List<Review> getReviews(@PathVariable Long salonId) {
        return reviewService.getReviewsBySalon(salonId);
    }


}

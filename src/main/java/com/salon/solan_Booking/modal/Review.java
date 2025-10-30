package com.salon.solan_Booking.modal;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor
@Entity
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reviewerName;
    private String message;
    private int rating; // 1 to 5 stars
    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "salon_id") // Assuming reviews are linked to a salon
    private Salon salon;


}

package com.salon.solan_Booking.payload1;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class CategoryDTO {

    private Long id;


    private String name;

    private String image;

    private Long salonId;
}

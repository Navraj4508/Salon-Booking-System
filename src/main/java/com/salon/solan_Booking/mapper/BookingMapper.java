package com.salon.solan_Booking.mapper;

import com.salon.solan_Booking.modal.Booking;
import com.salon.solan_Booking.payload1.BookingDTO;

public class BookingMapper {

    public static BookingDTO bookingToDTO( Booking booking){

        BookingDTO bookingDTO = new BookingDTO();

        bookingDTO.setId(booking.getId());
        bookingDTO.setCustomerId(booking.getCustomerId());
        bookingDTO.setStatus(booking.getStatus());
        bookingDTO.setEndTime(booking.getEndTime());
        bookingDTO.setStartTime(booking.getStartTime());
        bookingDTO.setSalonId(booking.getSalonId());
        bookingDTO.setServiceIds(booking.getServiceIds());

        return bookingDTO;

    }
}

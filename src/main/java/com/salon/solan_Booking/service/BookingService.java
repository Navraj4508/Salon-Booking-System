package com.salon.solan_Booking.service;

import com.salon.solan_Booking.modal.Booking;
import com.salon.solan_Booking.modal.SalonReport;
import com.salon.solan_Booking.payload.response.BookingStatus;
import com.salon.solan_Booking.payload1.BookingRequest;
import com.salon.solan_Booking.payload1.SalonDTO;
import com.salon.solan_Booking.payload1.ServiceOfferingDTO;
import com.salon.solan_Booking.payload1.UserDTO;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {


    Booking createBooking (BookingRequest booking,
                           UserDTO userDTO,
                           SalonDTO salonDTO,
                           Set<ServiceOfferingDTO> serviceOfferingDTOSet) throws Exception;

    List<Booking> getBookingByCustomer(Long customerId);
    List<Booking> getBookingBySalon(Long salonId);
    Booking getBookingById(Long id) throws Exception;
    Booking updateBooking(Long bookingId, BookingStatus status) throws Exception;
    List<Booking> getBookingsByDate(LocalDate date, Long salonId);
    SalonReport getSalonReport(Long salonId);

}

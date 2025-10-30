package com.salon.solan_Booking.service.impl;


import com.salon.solan_Booking.modal.Booking;
import com.salon.solan_Booking.modal.SalonReport;
import com.salon.solan_Booking.payload.response.BookingStatus;
import com.salon.solan_Booking.payload1.BookingRequest;
import com.salon.solan_Booking.payload1.SalonDTO;
import com.salon.solan_Booking.payload1.ServiceOfferingDTO;
import com.salon.solan_Booking.payload1.UserDTO;
import com.salon.solan_Booking.repository.BookingRepository;
import com.salon.solan_Booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;


    @Override
    public Booking createBooking(BookingRequest booking,
                                 UserDTO userDTO,
                                 SalonDTO salonDTO,
                                 Set<ServiceOfferingDTO> serviceOfferingDTOSet) throws Exception {

        int totalDuration = serviceOfferingDTOSet.stream()
                .mapToInt(ServiceOfferingDTO::getDuration)
                .sum();

        LocalDateTime bookingStartTime = booking.getStartTime();
        LocalDateTime bookingEndTime = bookingStartTime.plusMinutes(totalDuration);

        Boolean isSlotAvailable = isTimeSlotAvailable(salonDTO,bookingStartTime,bookingEndTime);

        int totalPrice = serviceOfferingDTOSet.stream()
                .mapToInt(ServiceOfferingDTO:: getPrice)
                .sum();

        Set<Long> idList = serviceOfferingDTOSet.stream()
                .map(ServiceOfferingDTO :: getId)
                .collect(Collectors.toSet());

        Booking newBooking = new Booking();
        newBooking.setCustomerId(userDTO.getId());
        newBooking.setSalonId(salonDTO.getId());
        newBooking.setServiceIds(idList);
        newBooking.setStatus(BookingStatus.PENDING);
        newBooking.setStartTime(bookingStartTime);
        newBooking.setEndTime(bookingEndTime);
        newBooking.setTotalPrice(totalPrice);

        return bookingRepository.save(newBooking);
    }

    private Boolean isTimeSlotAvailable(SalonDTO salonDTO,
                                        LocalDateTime bookingStartTime,
                                        LocalDateTime bookingEndTime) throws Exception {

        List<Booking> existingBookings = getBookingBySalon(salonDTO.getId());

        LocalDateTime salonOpenTime = salonDTO.getOpenTime().atDate(bookingStartTime.toLocalDate());
        LocalDateTime salonCloseTime = salonDTO.getCloseTime().atDate(bookingStartTime.toLocalDate());

        if(bookingStartTime.isBefore(salonOpenTime)
        || bookingEndTime.isAfter(salonCloseTime)){
            throw new Exception("Booking time must be within salon's working hours!");
        }

        for(Booking existingBooking : existingBookings){
            LocalDateTime existingBookingStartTime = existingBooking.getStartTime();
            LocalDateTime existingBookingEndTime = existingBooking.getEndTime();

            if(bookingStartTime.isBefore(existingBookingEndTime)
            && bookingEndTime.isAfter(existingBookingStartTime)){
                throw new Exception("Slot not available, Choose different time.");
            }

            if (bookingStartTime.isEqual(existingBookingStartTime)
            || bookingEndTime.isEqual(existingBookingEndTime)){
                throw  new Exception("Slot not available, Choose different time.");
            }

        }
        return true;



    }

    @Override
    public List<Booking> getBookingByCustomer(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingBySalon(Long salonId) {
        return bookingRepository.findBySalonId(salonId);
    }

    @Override
    public Booking getBookingById(Long id) throws Exception {

        Booking booking = bookingRepository.findById(id).orElse(null);
        if(booking == null){
            throw new Exception("Booking not found....");

        }

        return booking;
    }

    @Override
    public Booking updateBooking(Long bookingId, BookingStatus status) throws Exception {

        Booking booking  = getBookingById(bookingId);

        booking.setStatus(status);

        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingsByDate(LocalDate date, Long salonId) {

        List<Booking> allBooking =  getBookingBySalon(salonId);

        if(date == null){
            return allBooking;
        }
        return allBooking.stream()
                .filter(booking -> isSameDate(booking.getStartTime(),date) ||
                        isSameDate(booking.getEndTime(),date))
                .collect(Collectors.toList());


    }

    private boolean isSameDate(LocalDateTime dateTime, LocalDate date) {

        return dateTime.toLocalDate().isEqual(date);

    }

    @Override
    public SalonReport getSalonReport(Long salonId) {

        List<Booking> bookings = getBookingBySalon(salonId);

        Double totalEarnings = bookings.stream()
                .mapToDouble(Booking :: getTotalPrice)
                .sum();

        Integer totalbooking = bookings.size();

        List<Booking> cancelledBooking = bookings.stream()
                .filter(booking -> booking.getStatus().equals(BookingStatus.CANCELLED))
                        .collect(Collectors.toList());

        Double totalRefund = cancelledBooking.stream()
                .mapToDouble(Booking :: getTotalPrice)
                .sum();

        SalonReport report = new SalonReport();
        report.setSalonId(salonId);
        report.setCancelledBookings(cancelledBooking.size());
        report.setTotalBookings(totalbooking);
        report.setTotalEarning(totalEarnings);
        report.setTotalRefund(totalRefund);

        return report;
    }
}

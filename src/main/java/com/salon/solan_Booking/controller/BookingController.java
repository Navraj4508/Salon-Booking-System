package com.salon.solan_Booking.controller;


import com.salon.solan_Booking.mapper.BookingMapper;
import com.salon.solan_Booking.modal.Booking;
import com.salon.solan_Booking.modal.SalonReport;
import com.salon.solan_Booking.payload.response.BookingStatus;
import com.salon.solan_Booking.payload1.*;
import com.salon.solan_Booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;


    @PostMapping
    public ResponseEntity<Booking> createBooking(
            @RequestParam Long salonId,
            @RequestBody BookingRequest bookingRequest
            ) throws Exception {

        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);

        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(salonId);
        salonDTO.setOpenTime(LocalTime.now());
        salonDTO.setCloseTime(LocalTime.now().plusHours(12));

        Set<ServiceOfferingDTO> serviceOfferingDTOSet = new HashSet<>();

        ServiceOfferingDTO serviceOfferingDTO = new ServiceOfferingDTO();
        serviceOfferingDTO.setId(1L);
        serviceOfferingDTO.setPrice(399);
        serviceOfferingDTO.setDuration(45);
        serviceOfferingDTO.setName("Hair cut for men");

        serviceOfferingDTOSet.add(serviceOfferingDTO);

        Booking booking = bookingService.createBooking(bookingRequest,
                userDTO,
                salonDTO,
                serviceOfferingDTOSet);


        return ResponseEntity.ok(booking);



    }


    @GetMapping("/customer")
    public  ResponseEntity<Set<BookingDTO>> getBookingByCustomer(){

        List<Booking> bookings = bookingService.getBookingByCustomer(1L);

        return ResponseEntity.ok(getBookingDTOs(bookings));
    }

    private Set<BookingDTO> getBookingDTOs(List<Booking> bookings){
        return bookings.stream()
                .map(booking -> {
                    return BookingMapper.bookingToDTO(booking);
                }).collect(Collectors.toSet());
    }


    @GetMapping("/salon")
    public ResponseEntity<Set<BookingDTO>> getBookingsBySalon(){

        List<Booking> bookings = bookingService.getBookingBySalon(1L);

        return ResponseEntity.ok(getBookingDTOs(bookings));

    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDTO> getBookingsById(@PathVariable Long bookingId) throws Exception {

        Booking booking = bookingService.getBookingById(bookingId);

        return ResponseEntity.ok(BookingMapper.bookingToDTO(booking));

    }

    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingDTO> updateBookingStatus(@PathVariable Long bookingId,
                                                          @RequestParam BookingStatus status) throws Exception {


        Booking booking = bookingService.updateBooking(bookingId,status);

        return ResponseEntity.ok(BookingMapper.bookingToDTO(booking));

    }

    @GetMapping("/slot/salon/{salonId}/date/{date}")
    public ResponseEntity<List<BookingSlotDTO>> getBookedSlot(@PathVariable Long salonId,
                                                    @RequestParam LocalDate date) throws Exception {


        List<Booking> bookings = bookingService.getBookingsByDate(date,salonId);

        List<BookingSlotDTO> slotDTOS = bookings.stream()
                .map(booking -> {
                    BookingSlotDTO slotDTO = new BookingSlotDTO();
                    slotDTO.setStartTime(booking.getStartTime());
                    slotDTO.setEndTime(booking.getEndTime());
                    return slotDTO;
                }).toList();

        return ResponseEntity.ok(slotDTOS);

    }


    @GetMapping("/report")
    public ResponseEntity<SalonReport> getSalonReport() throws Exception {


        SalonReport report = bookingService.getSalonReport(1L);

        return ResponseEntity.ok(report);

    }







}

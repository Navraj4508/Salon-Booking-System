package com.salon.solan_Booking.service;

import com.salon.solan_Booking.modal.Salon;
import com.salon.solan_Booking.payload1.SalonDTO;
import com.salon.solan_Booking.payload1.UserDTO;

import java.util.List;

public interface SalonService {

    Salon createSalon(SalonDTO salonDTO, UserDTO userDTO);

    Salon updateSalon(SalonDTO salonDTO,UserDTO userDTO, Long salonId) throws Exception;

    List<Salon> getAllSalons();

    Salon getSalonById(Long salonId) throws Exception;

    Salon getSalonByOwnerId(Long ownerId);

    List<Salon> searchSalonByCity(String city);

}

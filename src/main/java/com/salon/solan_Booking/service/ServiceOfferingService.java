package com.salon.solan_Booking.service;

import com.salon.solan_Booking.modal.ServiceOffering;
import com.salon.solan_Booking.payload1.CategoryDTO;
import com.salon.solan_Booking.payload1.SalonDTO;
import com.salon.solan_Booking.payload1.ServiceOfferingDTO;

import java.util.Set;

public interface ServiceOfferingService {

    ServiceOffering createService(SalonDTO salonDTO,
                                  ServiceOfferingDTO serviceOfferingDTO,
                                  CategoryDTO categoryDTO);

    ServiceOffering updateService(Long serviceId, ServiceOffering serviceOffering) throws Exception;

    Set<ServiceOffering> getAllServiceBySalonId(Long salonId,Long categoryId);

    Set<ServiceOffering> getServiceByIds(Set<Long> ids);

    ServiceOffering getServicesById(Long id) throws Exception;
}

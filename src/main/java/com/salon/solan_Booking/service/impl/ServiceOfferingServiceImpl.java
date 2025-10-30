package com.salon.solan_Booking.service.impl;

import com.salon.solan_Booking.modal.ServiceOffering;
import com.salon.solan_Booking.payload1.CategoryDTO;
import com.salon.solan_Booking.payload1.SalonDTO;
import com.salon.solan_Booking.payload1.ServiceOfferingDTO;
import com.salon.solan_Booking.repository.ServiceOfferingRepository;
import com.salon.solan_Booking.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceOfferingServiceImpl implements ServiceOfferingService {

    private final ServiceOfferingRepository serviceOfferingRepository;


    @Override
    public ServiceOffering createService(SalonDTO salonDTO,
                                         ServiceOfferingDTO serviceOfferingDTO,
                                         CategoryDTO categoryDTO) {

        ServiceOffering serviceOffering = new ServiceOffering();
        serviceOffering.setImage(serviceOfferingDTO.getImage());
        serviceOffering.setSalonId(serviceOfferingDTO.getSalonId());
        serviceOffering.setName(serviceOfferingDTO.getName());
        serviceOffering.setDescription(serviceOfferingDTO.getDescription());
        serviceOffering.setCategory(categoryDTO.getId());
        serviceOffering.setPrice(serviceOfferingDTO.getPrice());
        serviceOffering.setDuration(serviceOfferingDTO.getDuration());
        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public ServiceOffering updateService(Long serviceId,
                                         ServiceOffering serviceOffering) throws Exception {
        ServiceOffering serviceOffering1 = serviceOfferingRepository
                .findById(serviceId).orElse(null);

        if(serviceOffering == null){
            throw new Exception("Service not exist with id "+serviceId);
        }

        assert serviceOffering1 != null;
        serviceOffering1.setImage(serviceOffering.getImage());
        serviceOffering1.setName(serviceOffering.getName());
        serviceOffering1.setDescription(serviceOffering.getDescription());
        serviceOffering1.setPrice(serviceOffering.getPrice());
        serviceOffering1.setDuration(serviceOffering.getDuration());
        return serviceOfferingRepository.save(serviceOffering1);

    }

    @Override
    public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {

        Set<ServiceOffering> services = serviceOfferingRepository
                .findBySalonId(salonId);

        if(categoryId != null){
            services = services.stream().filter((service) -> service.getCategory() != null &&
                    service.getCategory() == categoryId).collect(Collectors.toSet());
        }

        return services;
    }

    @Override
    public Set<ServiceOffering> getServiceByIds(Set<Long> ids) {
        List<ServiceOffering> services = serviceOfferingRepository.findAllById(ids);

        return new HashSet<>(services);
    }

    @Override
    public ServiceOffering getServicesById(Long id) throws Exception {

        ServiceOffering serviceOffering1 = serviceOfferingRepository
                .findById(id).orElse(null);

        if(serviceOffering1 == null){
            throw new Exception("Service not exist with id "+id);
        }
        return serviceOffering1;
    }
}

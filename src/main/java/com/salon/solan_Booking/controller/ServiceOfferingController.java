package com.salon.solan_Booking.controller;


import com.salon.solan_Booking.modal.Category;
import com.salon.solan_Booking.modal.ServiceOffering;
import com.salon.solan_Booking.payload1.CategoryDTO;
import com.salon.solan_Booking.payload1.SalonDTO;
import com.salon.solan_Booking.payload1.ServiceOfferingDTO;
import com.salon.solan_Booking.service.ServiceOfferingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/service-offering")
public class ServiceOfferingController {

    private ServiceOfferingService serviceOfferingService;


    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<ServiceOffering>> getServicesBySalonId(
            @PathVariable Long salonId,
            @RequestParam(required = false) Long categoryId
    ){

        Set<ServiceOffering> serviceOfferings = serviceOfferingService
                .getAllServiceBySalonId(salonId, categoryId);

        return ResponseEntity.ok(serviceOfferings);

    }


    @GetMapping("/{id}")
    public ResponseEntity<ServiceOffering> getServicesById(
            @PathVariable Long id
    ) throws Exception {

        ServiceOffering serviceOfferings = serviceOfferingService
                .getServicesById(id);

        return ResponseEntity.ok(serviceOfferings);

    }


    @GetMapping("/list/{ids}")
    public ResponseEntity<Set<ServiceOffering>> getServicesByIds(
            @PathVariable Set<Long> ids
    ){

        Set<ServiceOffering> serviceOfferings = serviceOfferingService
                .getServiceByIds(ids);

        return ResponseEntity.ok(serviceOfferings);

    }

    @PostMapping("/salon-owner")
    public ResponseEntity<ServiceOffering> createService(@RequestBody ServiceOfferingDTO serviceOfferingDTO){

        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(1L);

        CategoryDTO categoryDTO = new CategoryDTO();
        categoryDTO.setId(serviceOfferingDTO.getCategory());

        ServiceOffering serviceOfferings = serviceOfferingService
                .createService(salonDTO,serviceOfferingDTO,categoryDTO);

        return ResponseEntity.ok(serviceOfferings);
    }


    @PostMapping("/{id}")
    public ResponseEntity<ServiceOffering> updateService(@PathVariable Long id,
                                                         @RequestBody ServiceOffering serviceOffering) throws Exception {

        ServiceOffering serviceOfferings = serviceOfferingService
                .updateService(id,serviceOffering);

        return ResponseEntity.ok(serviceOfferings);
    }






}

package com.batuhanakpinar.rentaequipment.model.dto;

import com.batuhanakpinar.rentaequipment.model.enums.AppoinmentStatus;

import java.time.LocalDateTime;

public class AppointmentResponseDTO {
    private Long id;
    private String customerName;
    private AppoinmentStatus status;
    private String productName; // Müşteriye hangi ürünü kiraladığını ismen gösterelim
    private LocalDateTime startDate;
    private LocalDateTime endDate;
}

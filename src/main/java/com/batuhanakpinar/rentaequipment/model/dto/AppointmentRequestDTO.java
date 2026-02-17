package com.batuhanakpinar.rentaequipment.model.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data// Sadece DTO'larda @Data kullanabiliriz, güvenlidir.
public class AppointmentRequestDTO {
    private Long productId;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private LocalDateTime startDate;
    private  LocalDateTime endDate;
}

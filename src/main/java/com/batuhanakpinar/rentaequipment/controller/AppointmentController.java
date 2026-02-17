package com.batuhanakpinar.rentaequipment.controller;

import com.batuhanakpinar.rentaequipment.model.dto.AppointmentRequestDTO;
import com.batuhanakpinar.rentaequipment.model.dto.AppointmentResponseDTO;
import com.batuhanakpinar.rentaequipment.model.entity.Appointment;
import com.batuhanakpinar.rentaequipment.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // API uç noklataları yani endpointler
@RequestMapping("/api/appointment") //Tüm istekleri buraya topluyoruz
@RequiredArgsConstructor //Constructır injection işlemi için

public class AppointmentController {
    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentResponseDTO> create(@RequestBody AppointmentRequestDTO requestDTO) {
        // İsimleri eşitledik: 'requestDTO' gönderiyoruz
        return ResponseEntity.ok(appointmentService.createAppointment(requestDTO));
    }

    @GetMapping
    public ResponseEntity<List<AppointmentResponseDTO>> getAll() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<String> cancel(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
        return ResponseEntity.ok(id + " nolu randevunuz iptal edilmiştir.");
    }
}

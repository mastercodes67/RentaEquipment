package com.batuhanakpinar.rentaequipment.service;

import com.batuhanakpinar.rentaequipment.model.dto.AppointmentRequestDTO;
import com.batuhanakpinar.rentaequipment.model.dto.AppointmentResponseDTO;
import com.batuhanakpinar.rentaequipment.model.entity.Appointment;

import java.util.List;

public interface AppointmentService {
    // Eskiden Appointment dönüyordu, artık ResponseDTO dönecek!
    AppointmentResponseDTO createAppointment(AppointmentRequestDTO requestDTO);

    // Eskiden List<Appointment> dönüyordu, artık List<AppointmentResponseDTO>!
    List<AppointmentResponseDTO> getAllAppointments();

    void cancelAppointment(Long id); //Randevu iptali her durum için
}

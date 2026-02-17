package com.batuhanakpinar.rentaequipment.repository;

import com.batuhanakpinar.rentaequipment.model.entity.Appointment;
import com.batuhanakpinar.rentaequipment.model.enums.AppoinmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

        //Jpa bize  hazır olarak bize şu Fonksiyonları veriyor
        //save(appointment) , findById(id) , findAll()
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
    // Admin paneli için: Sadece durumuna göre randevuları getir (Örn: İptal edilenler)
    List<Appointment> findByStatus(AppoinmentStatus status);
            List<Appointment> id(Long id);
        }

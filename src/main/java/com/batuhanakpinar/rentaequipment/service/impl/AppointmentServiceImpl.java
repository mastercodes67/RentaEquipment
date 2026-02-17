package com.batuhanakpinar.rentaequipment.service.impl;

import com.batuhanakpinar.rentaequipment.model.entity.Appointment;
import com.batuhanakpinar.rentaequipment.model.entity.Product;
import com.batuhanakpinar.rentaequipment.model.enums.AppoinmentStatus;
import com.batuhanakpinar.rentaequipment.model.mapper.AppointmentMapper;
import com.batuhanakpinar.rentaequipment.repository.AppointmentRepository;
import com.batuhanakpinar.rentaequipment.repository.ProductRepository;
import com.batuhanakpinar.rentaequipment.service.AppointmentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    // 1. ADIM: Eksik olan repository'yi buraya ekledik!
    private final ProductRepository productRepository;
    private final AppointmentMapper appointmentMapper;

    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // 2. ADIM: İki metodu birleştirdik. Tek bir 'createAppointment' yeterli!
    @Override
    @Transactional
    public Appointment createAppointment(Appointment appointment) {
        // A. Ürünü veritabanından bulalım
        Product product = productRepository.findById(appointment.getProduct().getId())
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı!"));

        // B. Stok kontrolü yapalım
        if (product.getStockQuantity() <= 0) {
            throw new RuntimeException("Üzgünüz, bu ürünün stoğu kalmadı!");
        }

        // C. Stoktan 1 düşelim ve ürünü güncelleyelim
        product.setStockQuantity(product.getStockQuantity() - 1);
        productRepository.save(product);

        // D. Randevu durumunu PENDING yapıp kaydedelim
        appointment.setStatus(AppoinmentStatus.PENDING);
        return appointmentRepository.save(appointment);
    }
    @Override
    @Transactional
    public void cancelAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Randevu Bulunamadı"));

        if (appointment.getStatus() == AppoinmentStatus.CANCELLED) {
            throw new RuntimeException("Bu randevu zaten iptal edilmiş");
        }

        // Stok iadesi
        Product product = appointment.getProduct();
        product.setStockQuantity(product.getStockQuantity() + 1);
        productRepository.save(product);

        appointment.setStatus(AppoinmentStatus.CANCELLED);
        appointmentRepository.save(appointment);

        // NOT: Buradaki fazlalık 'requestDTO' kısmını sildik!
        System.out.println("Bildirim: Randevu iptal edildi.");
    }
}
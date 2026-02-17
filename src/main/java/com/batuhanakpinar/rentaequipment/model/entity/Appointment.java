package com.batuhanakpinar.rentaequipment.model.entity;

import com.batuhanakpinar.rentaequipment.model.enums.AppoinmentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "appointments")

public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String customerEmail;
    private String customerPhone;

    //Burada yorum ve dikkat edilmesi gereken yer var
    // Hangi ürünü kiralayacaksın (Çok sayıda randevu 1 tane ürüne gidebilir)
    //1 e Çok bir ilişki kurmak lazım burada
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private LocalDateTime startDate; // Kiralama başlangıç
    private LocalDateTime endDate;   // Kiralama bitiş

    @Enumerated(EnumType.STRING)
    private AppoinmentStatus status;

    private Double totalPrice; // Toplam tutar


}

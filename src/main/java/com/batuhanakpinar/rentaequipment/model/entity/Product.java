package com.batuhanakpinar.rentaequipment.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Table(name = "products")
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String name; // ürünün adı

    @Column(length = 1000)
    private String description;
    //private  Double dailyPrice;//günlük para miktarı --> Şimdilik bi kalsın bu
    private Integer stockQuantity; // stok adedi depoda kaç tane olduğunun datasını tutuyoruz
    //Şimdi aralarındaki ilişkileri kuralım

    //Burada birçok ürün  tek bir kategoriye aittir
    @ManyToOne
    @JoinColumn(name = "category_id") //Veritabanı ile bağlantıyı burada kuruyoruz
    private Category category;

    private Double totalPrice; // Toplam tutar //Ürünün fiyatını burada gösteriyoruz muhtemelen
}

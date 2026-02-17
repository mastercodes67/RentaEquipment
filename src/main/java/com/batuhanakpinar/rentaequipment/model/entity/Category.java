package com.batuhanakpinar.rentaequipment.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity // Veri Tabanı tablosu olduğunu belirttik
@Getter @Setter // Lombok : Kod kalabalığını temizler
@NoArgsConstructor @AllArgsConstructor //Boş ve Dolu Constructurlar
@Table(name = "categories") //Veritabanındaki Adını Verdik
public class Category
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; //Her Categorynin ID sini verdik
    @Column(nullable = false,unique = true)
    private String name; //Category "buzdolabı" , "Sokak araçları --> Kestane Arabası"

    //İlişkileri kuruyoruz şimdi
    //Bir kategoride birden fazla ürün olabilir
    // mappedBy = "category" demek "Bu ilişkinin patronu ürün tarafıdır"
    @OneToMany(mappedBy = "category" , cascade =  CascadeType.ALL)
    private List<Product> products;
}

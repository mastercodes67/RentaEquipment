package com.batuhanakpinar.rentaequipment.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductDTO {
    private Long id;
    @NotBlank(message = "Ürün adı boş olamaz")
    private String name;
    private String description;
    @Min(value = 0, message = "Fiyat 0'dan küçük olamaz")
    private Double dailyPrice;
    @Min(value = 0, message = "Stok eksi olamaz")
    private Integer stockQuantity;
    @NotNull(message = "Kategori seçilmelidir")
    private Long categoryId; // İşte sihirli dokunuş burası!
}

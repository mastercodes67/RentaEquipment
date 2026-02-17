package com.batuhanakpinar.rentaequipment.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryDTO {
    private Long id;
    @NotBlank(message = "Kategori adı boş olamaz")
    private String name;
}

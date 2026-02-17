package com.batuhanakpinar.rentaequipment.model.mapper;

import com.batuhanakpinar.rentaequipment.model.dto.CategoryDTO;
import com.batuhanakpinar.rentaequipment.model.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring") // Spring in bu mapper ı tanıması için kullanıyoruz
public interface CategoryMapper {
    CategoryDTO toDTO(Category category);
    Category toEntity(CategoryDTO categoryDTO);
}

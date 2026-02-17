package com.batuhanakpinar.rentaequipment.model.mapper;

import com.batuhanakpinar.rentaequipment.model.dto.ProductDTO;
import com.batuhanakpinar.rentaequipment.model.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    // Kaynak: category nesnesinin içindeki id -> Hedef: categoryId alanı
    @Mapping(source = "category_id" , target = "categoryId")
    ProductDTO toDTO(Product product);
    @Mapping(source = "category_id" , target = "categoryId")
    Product toEntity(ProductDTO productDTO);
}

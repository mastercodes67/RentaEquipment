package com.batuhanakpinar.rentaequipment.service;

import com.batuhanakpinar.rentaequipment.model.dto.ProductDTO;
import com.batuhanakpinar.rentaequipment.model.entity.Product;

import java.util.List;

public interface ProductService {
    ProductDTO save(ProductDTO productDTO);

    // List<Product> olan yeri List<ProductDTO> yapıyoruz
    List<ProductDTO> getAll();
}

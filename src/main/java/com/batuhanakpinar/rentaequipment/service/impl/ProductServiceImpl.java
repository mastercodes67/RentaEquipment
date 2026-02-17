package com.batuhanakpinar.rentaequipment.service.impl;

import com.batuhanakpinar.rentaequipment.model.dto.ProductDTO;
import com.batuhanakpinar.rentaequipment.model.entity.Product;
import com.batuhanakpinar.rentaequipment.model.mapper.ProductMapper;
import com.batuhanakpinar.rentaequipment.repository.ProductRepository;
import com.batuhanakpinar.rentaequipment.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.annotation.Annotation;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository; // Kütüphaneciyi çağırdık
    private final ProductMapper productMapper;

    @Override
    public ProductDTO save(ProductDTO productDTO) {
        Product product = productMapper.toEntity(productDTO);
        Product savedProduct = productRepository.save(product);
        return productMapper.toDTO(savedProduct);// Kaydet ve sonucu dön
    }

    @Override
    public List<ProductDTO> getAll() {
        // 1. Veritabanından tüm ürünleri (Entity) çek
        List<Product> products = productRepository.findAll();

        // 2. Stream ile her birini Mapper kullanarak DTO'ya çevir
        return products.stream()
                .map(productMapper::toDTO)
                .toList();
    }
}

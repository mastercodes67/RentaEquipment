package com.batuhanakpinar.rentaequipment.controller;

import com.batuhanakpinar.rentaequipment.model.dto.ProductDTO;
import com.batuhanakpinar.rentaequipment.model.entity.Product;
import com.batuhanakpinar.rentaequipment.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping
    // 1. Burayı ResponseEntity<ProductDTO> olarak güncelledik
    public ResponseEntity<ProductDTO> create (@Valid @RequestBody ProductDTO productDTO){
        // Buradan artık ProductDTO döndüğü için hata kaybolacak
        return ResponseEntity.ok(productService.save(productDTO));
    }

    @GetMapping
    // 2. Burayı da ResponseEntity<List<ProductDTO>> yapıyoruz
    public ResponseEntity<List<ProductDTO>> getAll(){
        return ResponseEntity.ok(productService.getAll());
    }
}

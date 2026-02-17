package com.batuhanakpinar.rentaequipment.controller;

import com.batuhanakpinar.rentaequipment.model.entity.Category;
import com.batuhanakpinar.rentaequipment.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<Category> create (@Valid @RequestBody Category category) {
        return ResponseEntity.ok(categoryService.save(category));
    }
    @GetMapping
    public ResponseEntity<List<Category>> getAll(){
        return ResponseEntity.ok(categoryService.getAll());
    }
}

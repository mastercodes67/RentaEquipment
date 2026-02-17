package com.batuhanakpinar.rentaequipment.service.impl;

import com.batuhanakpinar.rentaequipment.model.entity.Category;
import com.batuhanakpinar.rentaequipment.repository.CategoryRepository;
import com.batuhanakpinar.rentaequipment.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    @Override
    public Category save(Category category) {

        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }
}

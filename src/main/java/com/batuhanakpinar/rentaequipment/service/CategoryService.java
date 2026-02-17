package com.batuhanakpinar.rentaequipment.service;

import com.batuhanakpinar.rentaequipment.model.entity.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

public interface CategoryService {
    Category save(Category category);
    List<Category> getAll();
}

